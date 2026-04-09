package com.shop.framework.interceptor;

import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.LongValue;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.expression.operators.relational.EqualsTo;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.schema.Table;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.*;
import net.sf.jsqlparser.statement.update.Update;
import com.shop.common.annotation.IgnoreTenant;
import com.shop.common.core.tenant.TenantContextHolder;
import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.plugin.*;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.SystemMetaObject;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 多租户 SQL 拦截器
 * 自动为 SQL 添加租户隔离条件
 *
 * @author shop
 */
@Component
@Intercepts({
    @Signature(type = StatementHandler.class, method = "prepare", args = {Connection.class, Integer.class})
})
public class TenantLineInterceptor implements Interceptor {

    /**
     * 租户ID字段名
     */
    private static final String TENANT_ID_COLUMN = "tenant_id";

    /**
     * 忽略租户隔离的表
     */
    private static final Set<String> IGNORE_TABLES = new HashSet<>(Arrays.asList(
        "sys_tenant",
        "sys_tenant_package"
    ));

    /**
     * 超级管理员租户ID
     */
    private static final Long SUPER_ADMIN_TENANT_ID = 0L;

    /**
     * 方法缓存，避免重复反射
     * Key: mappedStatement.getId()
     * Value: 是否忽略租户
     */
    private final Map<String, Boolean> ignoreTenantCache = new ConcurrentHashMap<>();

    /**
     * 类级别的 @IgnoreTenant 注解缓存
     * Key: className
     * Value: 类是否有 @IgnoreTenant 注解
     */
    private final Map<String, Boolean> classAnnotationCache = new ConcurrentHashMap<>();

    /**
     * 方法级别的 @IgnoreTenant 注解缓存
     * Key: className + "." + methodName
     * Value: 方法是否有 @IgnoreTenant 注解
     */
    private final Map<String, Boolean> methodAnnotationCache = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        // 可以在这里进行一些初始化操作
    }

    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        // 获取租户ID
        Long tenantId = TenantContextHolder.getTenantId();

        // 如果没有租户ID，或者是超级管理员（tenantId = 0），不处理
        if (tenantId == null || SUPER_ADMIN_TENANT_ID.equals(tenantId)) {
            return invocation.proceed();
        }

        // 检查是否需要忽略租户过滤（使用缓存）
        if (isIgnoreTenantWithCache(invocation)) {
            return invocation.proceed();
        }

        // 获取 SQL 信息
        StatementHandler statementHandler = (StatementHandler) invocation.getTarget();
        MetaObject metaObject = SystemMetaObject.forObject(statementHandler);
        BoundSql boundSql = (BoundSql) metaObject.getValue("delegate.boundSql");
        MappedStatement mappedStatement = (MappedStatement) metaObject.getValue("delegate.mappedStatement");

        String originalSql = boundSql.getSql();
        String newSql = originalSql;

        try {
            Statement statement = CCJSqlParserUtil.parse(originalSql);

            if (mappedStatement.getSqlCommandType() == SqlCommandType.SELECT) {
                newSql = handleSelect(statement, tenantId);
            } else if (mappedStatement.getSqlCommandType() == SqlCommandType.UPDATE) {
                newSql = handleUpdate(statement, tenantId);
            } else if (mappedStatement.getSqlCommandType() == SqlCommandType.DELETE) {
                newSql = handleDelete(statement, tenantId);
            }
            // INSERT 语句不在这里处理，由业务代码手动设置 tenant_id

            // 修改 SQL
            if (!newSql.equals(originalSql)) {
                metaObject.setValue("delegate.boundSql.sql", newSql);
            }
        } catch (Exception e) {
            // SQL 解析失败，使用原 SQL
            System.err.println("TenantLineInterceptor SQL parse error: " + e.getMessage());
        }

        return invocation.proceed();
    }

    /**
     * 使用缓存检查是否需要忽略租户过滤
     */
    private boolean isIgnoreTenantWithCache(Invocation invocation) {
        StatementHandler statementHandler = (StatementHandler) invocation.getTarget();
        MetaObject metaObject = SystemMetaObject.forObject(statementHandler);
        MappedStatement mappedStatement = (MappedStatement) metaObject.getValue("delegate.mappedStatement");

        String id = mappedStatement.getId();

        // 从缓存获取
        Boolean cached = ignoreTenantCache.get(id);
        if (cached != null) {
            return cached;
        }

        // 计算并缓存结果
        boolean result = isIgnoreTenant(id);
        ignoreTenantCache.put(id, result);
        return result;
    }

    /**
     * 检查是否需要忽略租户过滤（带缓存）
     */
    private boolean isIgnoreTenant(String mappedStatementId) {
        String className = mappedStatementId.substring(0, mappedStatementId.lastIndexOf("."));
        String methodName = mappedStatementId.substring(mappedStatementId.lastIndexOf(".") + 1);

        try {
            // 先检查类级别的缓存
            Boolean classHasAnnotation = classAnnotationCache.get(className);
            if (classHasAnnotation == null) {
                Class<?> clazz = Class.forName(className);
                IgnoreTenant ignoreTenant = AnnotationUtils.findAnnotation(clazz, IgnoreTenant.class);
                classHasAnnotation = ignoreTenant != null;
                classAnnotationCache.put(className, classHasAnnotation);

                if (classHasAnnotation) {
                    return true;
                }
            } else if (classHasAnnotation) {
                return true;
            }

            // 检查方法级别的缓存
            String methodKey = className + "." + methodName;
            Boolean methodHasAnnotation = methodAnnotationCache.get(methodKey);
            if (methodHasAnnotation == null) {
                Class<?> clazz = Class.forName(className);
                Method method = null;

                // 查找方法
                for (Method m : clazz.getMethods()) {
                    if (m.getName().equals(methodName)) {
                        method = m;
                        break;
                    }
                }

                if (method != null) {
                    IgnoreTenant ignoreTenant = AnnotationUtils.findAnnotation(method, IgnoreTenant.class);
                    methodHasAnnotation = ignoreTenant != null;
                } else {
                    methodHasAnnotation = false;
                }
                methodAnnotationCache.put(methodKey, methodHasAnnotation);
            }

            return methodHasAnnotation;
        } catch (Exception e) {
            System.err.println("TenantLineInterceptor check annotation error: " + e.getMessage());
            return false;
        }
    }

    /**
     * 处理 SELECT 语句
     */
    private String handleSelect(Statement statement, Long tenantId) {
        Select select = (Select) statement;
        PlainSelect plainSelect = (PlainSelect) select.getSelectBody();

        // 获取主表
        FromItem fromItem = plainSelect.getFromItem();
        if (fromItem instanceof Table) {
            Table table = (Table) fromItem;
            if (isIgnoreTable(table.getName())) {
                return statement.toString();
            }

            // 添加 WHERE 条件
            Expression where = plainSelect.getWhere();
            Expression tenantCondition = createTenantCondition(
                table.getAlias() != null ? table.getAlias().getName() : null, tenantId);

            if (where == null) {
                plainSelect.setWhere(tenantCondition);
            } else {
                plainSelect.setWhere(new AndExpression(where, tenantCondition));
            }
        }

        // 处理 JOIN
        List<Join> joins = plainSelect.getJoins();
        if (joins != null) {
            for (Join join : joins) {
                FromItem rightItem = join.getRightItem();
                if (rightItem instanceof Table) {
                    Table joinTable = (Table) rightItem;
                    if (!isIgnoreTable(joinTable.getName())) {
                        Expression onExpression = join.getOnExpression();
                        Expression tenantCondition = createTenantCondition(
                            joinTable.getAlias() != null ? joinTable.getAlias().getName() : joinTable.getName(), tenantId);

                        if (onExpression == null) {
                            join.setOnExpression(tenantCondition);
                        } else {
                            join.setOnExpression(new AndExpression(onExpression, tenantCondition));
                        }
                    }
                }
            }
        }

        return select.toString();
    }

    /**
     * 处理 UPDATE 语句
     */
    private String handleUpdate(Statement statement, Long tenantId) {
        Update update = (Update) statement;
        Table table = update.getTable();

        if (isIgnoreTable(table.getName())) {
            return statement.toString();
        }

        // 添加 WHERE 条件
        Expression where = update.getWhere();
        Expression tenantCondition = createTenantCondition(
            table.getAlias() != null ? table.getAlias().getName() : null, tenantId);

        if (where == null) {
            update.setWhere(tenantCondition);
        } else {
            update.setWhere(new AndExpression(where, tenantCondition));
        }

        return update.toString();
    }

    /**
     * 处理 DELETE 语句
     */
    private String handleDelete(Statement statement, Long tenantId) {
        net.sf.jsqlparser.statement.delete.Delete delete = (net.sf.jsqlparser.statement.delete.Delete) statement;
        Table table = delete.getTable();

        if (isIgnoreTable(table.getName())) {
            return statement.toString();
        }

        // 添加 WHERE 条件
        Expression where = delete.getWhere();
        Expression tenantCondition = createTenantCondition(
            table.getAlias() != null ? table.getAlias().getName() : null, tenantId);

        if (where == null) {
            delete.setWhere(tenantCondition);
        } else {
            delete.setWhere(new AndExpression(where, tenantCondition));
        }

        return delete.toString();
    }

    /**
     * 创建租户条件表达式
     */
    private Expression createTenantCondition(String alias, Long tenantId) {
        String columnName = alias != null ? alias + "." + TENANT_ID_COLUMN : TENANT_ID_COLUMN;
        EqualsTo equalsTo = new EqualsTo();
        equalsTo.setLeftExpression(new Column(columnName));
        equalsTo.setRightExpression(new LongValue(tenantId));
        return equalsTo;
    }

    /**
     * 检查表是否需要忽略租户隔离
     */
    private boolean isIgnoreTable(String tableName) {
        return IGNORE_TABLES.contains(tableName.toLowerCase());
    }

    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }

    @Override
    public void setProperties(Properties properties) {
    }
}
