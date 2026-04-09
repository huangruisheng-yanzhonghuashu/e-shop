# Shop 项目多租户实现计划 - 原生 MyBatis 方案

## 一、项目现状分析

### 1.1 技术架构
- **后端**: Spring Boot 3.3.7 + Spring Security + MyBatis 3.0.5 + JWT
- **前端**: Vue 3 + Vite + Element Plus
- **数据库**: MySQL + Redis
- **项目结构**: 多模块 Maven 项目

### 1.2 现有模块结构
```
shop-admin          - 管理后台启动模块
shop-admin-ui       - 前端 Vue3 项目
shop-common         - 公共工具模块
shop-framework      - 框架核心模块（安全、拦截器、配置等）
shop-system         - 系统管理模块（用户、角色、菜单等）
shop-core           - 业务核心模块（商品等）
shop-quartz         - 定时任务模块
shop-generator      - 代码生成模块
```

### 1.3 核心数据表（需要租户隔离）
| 表名 | 说明 | 是否需要租户隔离 |
|------|------|-----------------|
| sys_user | 用户表 | ✅ 是 |
| sys_role | 角色表 | ✅ 是 |
| sys_dept | 部门表 | ✅ 是 |
| sys_menu | 菜单表 | ✅ 是 |
| sys_post | 岗位表 | ✅ 是 |
| sys_dict_type | 字典类型表 | ✅ 是 |
| sys_dict_data | 字典数据表 | ✅ 是 |
| sys_config | 参数配置表 | ✅ 是 |
| sys_notice | 通知公告表 | ✅ 是 |
| sys_user_role | 用户角色关联表 | ✅ 是 |
| sys_role_menu | 角色菜单关联表 | ✅ 是 |
| sys_role_dept | 角色部门关联表 | ✅ 是 |
| sys_user_post | 用户岗位关联表 | ✅ 是 |
| sys_oper_log | 操作日志表 | ✅ 是 |
| sys_logininfor | 登录日志表 | ✅ 是 |
| sys_job | 定时任务表 | ⚠️ 可选 |
| sys_job_log | 定时任务日志表 | ⚠️ 可选 |
| gen_table | 代码生成业务表 | ✅ 是 |
| gen_table_column | 代码生成字段表 | ✅ 是 |
| shop_product | 商品表 | ✅ 是 |
| shop_product_category | 商品分类表 | ✅ 是 |

---

## 二、租户隔离方案设计（不使用 MyBatis-Plus）

### 2.1 租户识别方式
采用 **共享数据库 + 共享 Schema + 租户ID字段隔离** 方案（Shared Database, Shared Schema）

**租户识别途径**（按优先级）：
1. **Token 方式**: JWT Token 中携带租户ID（主要方式）
2. **请求头方式**: `X-Tenant-Id` 请求头（开放平台场景）
3. **域名方式**: 根据子域名识别租户（如 `tenant1.shop.com`）

### 2.2 技术实现方案（原生 MyBatis）

由于不使用 MyBatis-Plus，我们需要自定义实现多租户功能：

#### 方案：自定义 MyBatis 拦截器 + AOP

**核心组件**：
1. **TenantContextHolder** - 租户上下文持有者（ThreadLocal）
2. **TenantLineInterceptor** - MyBatis SQL 拦截器（自动添加租户条件）
3. **TenantContextFilter** - 租户上下文过滤器（从 Token/Header 提取租户ID）
4. **TenantAnnotation** - 注解支持（跳过租户过滤）

**实现原理**：
- 通过 MyBatis `Interceptor` 拦截 SQL 执行
- 使用 `JSqlParser` 解析和修改 SQL
- 自动为查询添加 `tenant_id = ?` 条件
- 为插入自动设置 `tenant_id` 字段

---

## 三、详细实现步骤

### 阶段一：基础架构改造

#### 3.1.1 添加依赖

在根 `pom.xml` 中添加 JSqlParser 依赖（用于 SQL 解析）：

```xml
<properties>
    <!-- 添加 JSqlParser 版本 -->
    <jsqlparser.version>4.9</jsqlparser.version>
</properties>

<dependencyManagement>
    <dependencies>
        <!-- JSqlParser SQL解析器 -->
        <dependency>
            <groupId>com.github.jsqlparser</groupId>
            <artifactId>jsqlparser</artifactId>
            <version>${jsqlparser.version}</version>
        </dependency>
    </dependencies>
</dependencyManagement>
```

在 `shop-framework` 的 `pom.xml` 中添加依赖：

```xml
<dependency>
    <groupId>com.github.jsqlparser</groupId>
    <artifactId>jsqlparser</artifactId>
</dependency>
```

#### 3.1.2 创建租户上下文持有者

在 `shop-common` 模块创建 `TenantContextHolder.java`：

```java
package com.shop.common.core.tenant;

/**
 * 租户上下文持有者
 */
public class TenantContextHolder {
    
    private static final ThreadLocal<Long> TENANT_ID = new ThreadLocal<>();
    
    /**
     * 设置租户ID
     */
    public static void setTenantId(Long tenantId) {
        TENANT_ID.set(tenantId);
    }
    
    /**
     * 获取租户ID
     */
    public static Long getTenantId() {
        return TENANT_ID.get();
    }
    
    /**
     * 清除租户ID
     */
    public static void clear() {
        TENANT_ID.remove();
    }
    
    /**
     * 获取租户ID（带默认值）
     */
    public static Long getTenantId(Long defaultValue) {
        Long tenantId = TENANT_ID.get();
        return tenantId != null ? tenantId : defaultValue;
    }
}
```

#### 3.1.3 创建忽略租户注解

在 `shop-common` 模块创建 `IgnoreTenant.java`：

```java
package com.shop.common.annotation;

import java.lang.annotation.*;

/**
 * 忽略租户隔离注解
 * 用于超级管理员查询或跨租户操作
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IgnoreTenant {
    
    /**
     * 忽略原因说明
     */
    String value() default "";
}
```

#### 3.1.4 修改 BaseEntity 基类

在 `shop-common` 模块的 `BaseEntity.java` 中添加租户ID字段：

```java
/** 租户ID */
private Long tenantId;

public Long getTenantId() {
    return tenantId;
}

public void setTenantId(Long tenantId) {
    this.tenantId = tenantId;
}
```

#### 3.1.5 创建租户 SQL 拦截器

在 `shop-framework` 模块创建 `TenantLineInterceptor.java`：

```java
package com.shop.framework.interceptor;

import com.github.jsqlparser.expression.Expression;
import com.github.jsqlparser.expression.LongValue;
import com.github.jsqlparser.expression.operators.conditional.AndExpression;
import com.github.jsqlparser.expression.operators.relational.EqualsTo;
import com.github.jsqlparser.parser.CCJSqlParserUtil;
import com.github.jsqlparser.schema.Column;
import com.github.jsqlparser.schema.Table;
import com.github.jsqlparser.statement.Statement;
import com.github.jsqlparser.statement.insert.Insert;
import com.github.jsqlparser.statement.select.*;
import com.github.jsqlparser.statement.update.Update;
import com.shop.common.annotation.IgnoreTenant;
import com.shop.common.core.tenant.TenantContextHolder;
import com.shop.common.utils.StringUtils;
import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.plugin.*;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.SystemMetaObject;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.sql.Connection;
import java.util.*;

/**
 * 多租户 SQL 拦截器
 * 自动为 SQL 添加租户隔离条件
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
    
    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        // 获取租户ID
        Long tenantId = TenantContextHolder.getTenantId();
        
        // 如果没有租户ID，不处理
        if (tenantId == null) {
            return invocation.proceed();
        }
        
        // 检查是否需要忽略租户过滤
        if (isIgnoreTenant(invocation)) {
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
            } else if (mappedStatement.getSqlCommandType() == SqlCommandType.INSERT) {
                newSql = handleInsert(statement, tenantId);
            } else if (mappedStatement.getSqlCommandType() == SqlCommandType.UPDATE) {
                newSql = handleUpdate(statement, tenantId);
            }
            
            // 修改 SQL
            if (!newSql.equals(originalSql)) {
                metaObject.setValue("delegate.boundSql.sql", newSql);
            }
        } catch (Exception e) {
            // SQL 解析失败，使用原 SQL
            e.printStackTrace();
        }
        
        return invocation.proceed();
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
            if (IGNORE_TABLES.contains(table.getName().toLowerCase())) {
                return statement.toString();
            }
            
            // 添加 WHERE 条件
            Expression where = plainSelect.getWhere();
            Expression tenantCondition = createTenantCondition(table.getAlias() != null ? table.getAlias().getName() : null, tenantId);
            
            if (where == null) {
                plainSelect.setWhere(tenantCondition);
            } else {
                plainSelect.setWhere(new AndExpression(where, tenantCondition));
            }
        }
        
        return select.toString();
    }
    
    /**
     * 处理 INSERT 语句
     */
    private String handleInsert(Statement statement, Long tenantId) {
        Insert insert = (Insert) statement;
        Table table = insert.getTable();
        
        if (IGNORE_TABLES.contains(table.getName().toLowerCase())) {
            return statement.toString();
        }
        
        // 添加 tenant_id 列和值
        List<Column> columns = insert.getColumns();
        List<Expression> values = insert.getItemsList().getExpressions();
        
        // 检查是否已存在 tenant_id
        boolean hasTenantId = columns.stream()
            .anyMatch(col -> TENANT_ID_COLUMN.equals(col.getColumnName().toLowerCase()));
        
        if (!hasTenantId) {
            columns.add(new Column(TENANT_ID_COLUMN));
            values.add(new LongValue(tenantId));
        }
        
        return insert.toString();
    }
    
    /**
     * 处理 UPDATE 语句
     */
    private String handleUpdate(Statement statement, Long tenantId) {
        Update update = (Update) statement;
        Table table = update.getTable();
        
        if (IGNORE_TABLES.contains(table.getName().toLowerCase())) {
            return statement.toString();
        }
        
        // 添加 WHERE 条件
        Expression where = update.getWhere();
        Expression tenantCondition = createTenantCondition(null, tenantId);
        
        if (where == null) {
            update.setWhere(tenantCondition);
        } else {
            update.setWhere(new AndExpression(where, tenantCondition));
        }
        
        return update.toString();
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
     * 检查是否需要忽略租户过滤
     */
    private boolean isIgnoreTenant(Invocation invocation) {
        StatementHandler statementHandler = (StatementHandler) invocation.getTarget();
        MetaObject metaObject = SystemMetaObject.forObject(statementHandler);
        MappedStatement mappedStatement = (MappedStatement) metaObject.getValue("delegate.mappedStatement");
        
        String id = mappedStatement.getId();
        String className = id.substring(0, id.lastIndexOf("."));
        String methodName = id.substring(id.lastIndexOf(".") + 1);
        
        try {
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
                // 检查方法上的注解
                IgnoreTenant ignoreTenant = AnnotationUtils.findAnnotation(method, IgnoreTenant.class);
                if (ignoreTenant != null) {
                    return true;
                }
                
                // 检查类上的注解
                ignoreTenant = AnnotationUtils.findAnnotation(clazz, IgnoreTenant.class);
                if (ignoreTenant != null) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }
    
    @Override
    public void setProperties(Properties properties) {
    }
}
```

#### 3.1.6 注册 MyBatis 拦截器

修改 `MyBatisConfig.java`，添加拦截器注册：

```java
@Autowired
private TenantLineInterceptor tenantLineInterceptor;

@Bean
public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception
{
    String typeAliasesPackage = env.getProperty("mybatis.typeAliasesPackage");
    String mapperLocations = env.getProperty("mybatis.mapperLocations");
    String configLocation = env.getProperty("mybatis.configLocation");
    typeAliasesPackage = setTypeAliasesPackage(typeAliasesPackage);
    VFS.addImplClass(SpringBootVFS.class);

    final SqlSessionFactoryBean sessionFactory = new SqlSessionFactoryBean();
    sessionFactory.setDataSource(dataSource);
    sessionFactory.setTypeAliasesPackage(typeAliasesPackage);
    sessionFactory.setMapperLocations(resolveMapperLocations(StringUtils.split(mapperLocations, ",")));
    sessionFactory.setConfigLocation(new DefaultResourceLoader().getResource(configLocation));
    
    // 添加多租户拦截器
    sessionFactory.setPlugins(tenantLineInterceptor);
    
    return sessionFactory.getObject();
}
```

### 阶段二：登录认证改造

#### 3.2.1 创建租户信息表

执行 `sql/tenant_migration.sql` 中的 SQL：

```sql
-- 租户信息表
CREATE TABLE sys_tenant (
    tenant_id       bigint(20)      NOT NULL AUTO_INCREMENT COMMENT '租户ID',
    tenant_name     varchar(100)    NOT NULL                COMMENT '租户名称',
    tenant_code     varchar(50)     NOT NULL                COMMENT '租户编码（唯一）',
    contact_name    varchar(50)     DEFAULT ''              COMMENT '联系人',
    contact_phone   varchar(20)     DEFAULT ''              COMMENT '联系电话',
    contact_email   varchar(100)    DEFAULT ''              COMMENT '联系邮箱',
    status          char(1)         DEFAULT '0'             COMMENT '状态（0正常 1停用）',
    expire_time     datetime        DEFAULT NULL            COMMENT '过期时间',
    user_count      int(11)         DEFAULT 0               COMMENT '用户数量限制',
    remark          varchar(500)    DEFAULT NULL            COMMENT '备注',
    del_flag        char(1)         DEFAULT '0'             COMMENT '删除标志',
    create_by       varchar(64)     DEFAULT ''              COMMENT '创建者',
    create_time     datetime                                COMMENT '创建时间',
    update_by       varchar(64)     DEFAULT ''              COMMENT '更新者',
    update_time     datetime                                COMMENT '更新时间',
    PRIMARY KEY (tenant_id),
    UNIQUE KEY uk_tenant_code (tenant_code)
) ENGINE=InnoDB COMMENT='租户信息表';

-- 初始化默认租户
INSERT INTO sys_tenant (tenant_id, tenant_name, tenant_code, status, create_time) 
VALUES (1, '默认租户', 'default', '0', NOW());
```

#### 3.2.2 修改 LoginUser

在 `LoginUser` 中添加租户ID字段（需要找到 LoginUser 类）：

```java
/** 租户ID */
private Long tenantId;

// 构造方法中添加 tenantId
public LoginUser(Long userId, Long deptId, Long tenantId, SysUser user, Set<String> permissions) {
    this.userId = userId;
    this.deptId = deptId;
    this.tenantId = tenantId;
    this.user = user;
    this.permissions = permissions;
}

// getter/setter
public Long getTenantId() {
    return tenantId;
}

public void setTenantId(Long tenantId) {
    this.tenantId = tenantId;
}
```

#### 3.2.3 修改 SysUser 实体

确保 `SysUser` 继承 `BaseEntity` 以获取 `tenantId` 字段。

#### 3.2.4 修改 UserDetailsServiceImpl

在创建 LoginUser 时传入租户ID：

```java
public UserDetails createLoginUser(SysUser user) {
    return new LoginUser(
        user.getUserId(), 
        user.getDeptId(), 
        user.getTenantId(),  // 添加租户ID
        user, 
        permissionService.getMenuPermission(user)
    );
}
```

#### 3.2.5 创建租户上下文过滤器

在 `shop-framework` 模块创建 `TenantContextFilter.java`：

```java
package com.shop.framework.security.filter;

import com.shop.common.core.tenant.TenantContextHolder;
import com.shop.common.utils.StringUtils;
import com.shop.framework.web.service.TokenService;
import com.shop.system.domain.SysUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 租户上下文过滤器
 * 从请求中提取租户ID并设置到上下文中
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 2) // 在 JwtAuthenticationTokenFilter 之后
public class TenantContextFilter extends OncePerRequestFilter {
    
    @Autowired
    private TokenService tokenService;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                     HttpServletResponse response, 
                                     FilterChain chain) throws ServletException, IOException {
        try {
            // 1. 优先从请求头获取租户ID（用于开放平台等场景）
            String tenantIdHeader = request.getHeader("X-Tenant-Id");
            if (StringUtils.isNotEmpty(tenantIdHeader)) {
                TenantContextHolder.setTenantId(Long.valueOf(tenantIdHeader));
            } else {
                // 2. 从 Token 获取租户ID
                SysUser loginUser = tokenService.getLoginUser(request);
                if (loginUser != null && loginUser.getTenantId() != null) {
                    TenantContextHolder.setTenantId(loginUser.getTenantId());
                }
            }
            
            chain.doFilter(request, response);
        } finally {
            // 请求结束后清除租户上下文
            TenantContextHolder.clear();
        }
    }
}
```

### 阶段三：业务层改造

#### 3.3.1 修改用户管理服务

在 `SysUserServiceImpl` 中添加租户ID处理：

```java
@Override
public int insertUser(SysUser user) {
    // 自动设置当前租户ID
    if (user.getTenantId() == null) {
        user.setTenantId(TenantContextHolder.getTenantId());
    }
    // ... 现有逻辑 ...
}

@Override
public List<SysUser> selectUserList(SysUser user) {
    // 自动设置当前租户ID作为查询条件
    if (user.getTenantId() == null) {
        user.setTenantId(TenantContextHolder.getTenantId());
    }
    // ... 现有逻辑 ...
}
```

#### 3.3.2 创建租户管理服务

创建租户管理相关接口和实现：

```java
// SysTenant.java
public class SysTenant extends BaseEntity {
    private Long tenantId;
    private String tenantName;
    private String tenantCode;
    private String contactName;
    private String contactPhone;
    private String contactEmail;
    private String status;
    private Date expireTime;
    private Integer userCount;
    private String remark;
    // ... getter/setter
}

// ISysTenantService.java
public interface ISysTenantService {
    List<SysTenant> selectTenantList(SysTenant tenant);
    SysTenant selectTenantById(Long tenantId);
    SysTenant selectTenantByCode(String tenantCode);
    int insertTenant(SysTenant tenant);
    int updateTenant(SysTenant tenant);
    int deleteTenantById(Long tenantId);
}
```

### 阶段四：超级管理员改造

#### 3.4.1 创建超级管理员判断工具

在 `shop-common` 模块创建 `SuperAdminUtil.java`：

```java
package com.shop.common.utils;

import com.shop.common.core.tenant.TenantContextHolder;

/**
 * 超级管理员工具类
 */
public class SuperAdminUtil {
    
    private static final Long SUPER_ADMIN_TENANT_ID = 0L;
    
    /**
     * 判断是否为超级管理员
     */
    public static boolean isSuperAdmin() {
        // 可以通过权限判断
        // return SecurityUtils.getLoginUser().getPermissions().contains("*:*:*");
        
        // 或者通过租户ID判断（0 表示超级管理员）
        Long tenantId = TenantContextHolder.getTenantId();
        return SUPER_ADMIN_TENANT_ID.equals(tenantId);
    }
    
    /**
     * 临时设置为超级管理员上下文（用于跨租户查询）
     */
    public static void setSuperAdminContext() {
        TenantContextHolder.setTenantId(SUPER_ADMIN_TENANT_ID);
    }
}
```

#### 3.4.2 修改 SQL 拦截器支持超级管理员

修改 `TenantLineInterceptor` 中的 `intercept` 方法：

```java
@Override
public Object intercept(Invocation invocation) throws Throwable {
    // 获取租户ID
    Long tenantId = TenantContextHolder.getTenantId();
    
    // 如果没有租户ID，或者是超级管理员（tenantId = 0），不处理
    if (tenantId == null || tenantId == 0L) {
        return invocation.proceed();
    }
    
    // ... 其余逻辑不变
}
```

### 阶段五：前端改造

#### 3.5.1 修改登录页面

在登录表单中添加租户编码输入：

```vue
<el-form-item prop="tenantCode">
  <el-input 
    v-model="loginForm.tenantCode" 
    placeholder="请输入租户编码"
    prefix-icon="OfficeBuilding"
  />
</el-form-item>
```

#### 3.5.2 修改请求拦截器

在 `request.js` 中添加租户ID请求头：

```javascript
service.interceptors.request.use(config => {
    // ... 现有逻辑 ...
    
    // 从 store 获取租户ID并添加到请求头
    const tenantId = store.getters.tenantId;
    if (tenantId) {
        config.headers['X-Tenant-Id'] = tenantId;
    }
    
    return config;
});
```

### 阶段六：数据迁移

执行完整的迁移脚本 `sql/tenant_migration.sql`：

1. 创建租户信息表
2. 为现有表添加 tenant_id 字段
3. 初始化默认租户
4. 更新现有数据归属到默认租户
5. 添加索引优化查询

---

## 四、代码生成器改造

### 4.1 修改代码生成模板

修改 `domain.java.vm`：

```java
public class ${ClassName} extends BaseEntity {
    // 继承 BaseEntity 自动获得 tenantId 字段
    
    // 主键
    @Excel(name = "${comment}")
    private ${pkColumn.javaType} ${pkColumn.javaField};
    
    // ... 其他字段 ...
}
```

---

## 五、测试计划

### 5.1 单元测试
- 测试租户上下文传递
- 测试 SQL 拦截器
- 测试登录认证流程

### 5.2 集成测试
- 测试多租户数据隔离
- 测试超级管理员跨租户访问
- 测试租户切换

---

## 六、部署与上线

### 6.1 数据库迁移脚本
- `V1.0__add_tenant_tables.sql` - 创建租户相关表
- `V1.1__add_tenant_id_column.sql` - 添加租户ID字段
- `V1.2__migrate_tenant_data.sql` - 迁移现有数据
- `V1.3__add_tenant_constraints.sql` - 添加约束

### 6.2 配置检查清单
- [ ] JSqlParser 依赖添加正确
- [ ] MyBatis 拦截器注册正确
- [ ] 租户过滤器顺序正确
- [ ] 忽略的表配置完整

### 6.3 回滚方案
- 保留原始表结构备份
- 准备回滚 SQL 脚本
- 记录所有变更点

---

## 七、风险与注意事项

### 7.1 潜在风险
1. **SQL 解析性能**: JSqlParser 解析 SQL 会带来一定性能开销
2. **复杂 SQL 支持**: 某些复杂 SQL 可能解析失败
3. **数据泄露风险**: 租户隔离失效可能导致数据泄露

### 7.2 注意事项
1. 所有新表必须包含 `tenant_id` 字段
2. 复杂 SQL 需要测试确保拦截器能正确处理
3. 超级管理员操作时需要特别注意跨租户数据操作
4. 日志记录中需要包含租户信息以便排查问题

---

## 八、实现时间估算

| 阶段 | 预计时间 | 优先级 |
|------|---------|--------|
| 阶段一：基础架构改造 | 3-4 天 | P0 |
| 阶段二：登录认证改造 | 2-3 天 | P0 |
| 阶段三：业务层改造 | 2-3 天 | P1 |
| 阶段四：超级管理员改造 | 1-2 天 | P1 |
| 阶段五：前端改造 | 2-3 天 | P1 |
| 阶段六：数据迁移 | 1-2 天 | P0 |
| 测试与修复 | 3-5 天 | P0 |
| **总计** | **14-22 天** | - |

---

## 九、与原 MyBatis-Plus 方案对比

| 特性 | 原生 MyBatis 方案 | MyBatis-Plus 方案 |
|------|------------------|-------------------|
| 依赖引入 | 仅 JSqlParser | MyBatis-Plus 全套 |
| 代码侵入性 | 低 | 极低 |
| 灵活性 | 高（可自定义） | 中（插件配置） |
| 维护成本 | 中（需维护拦截器） | 低（社区维护） |
| SQL 兼容性 | 需测试验证 | 成熟稳定 |
| 性能 | 略低（自定义解析） | 高（官方优化） |

---

*文档版本: v1.0*
*创建日期: 2026-04-09*
*作者: AI Assistant*
