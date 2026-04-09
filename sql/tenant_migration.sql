-- ========================================================
-- Shop 项目多租户改造数据库迁移脚本
-- ========================================================

-- ----------------------------
-- 1、创建租户信息表
-- ----------------------------
DROP TABLE IF EXISTS sys_tenant;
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

-- ----------------------------
-- 2、初始化默认租户
-- ----------------------------
INSERT INTO sys_tenant (tenant_id, tenant_name, tenant_code, status, create_time) 
VALUES (1, '默认租户', 'default', '0', NOW());

-- ----------------------------
-- 3、为现有表添加租户ID字段
-- ----------------------------

-- 部门表
ALTER TABLE sys_dept ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER dept_id;
ALTER TABLE sys_dept ADD INDEX idx_tenant_id (tenant_id);

-- 用户表
ALTER TABLE sys_user ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER user_id;
ALTER TABLE sys_user ADD INDEX idx_tenant_id (tenant_id);

-- 岗位表
ALTER TABLE sys_post ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER post_id;
ALTER TABLE sys_post ADD INDEX idx_tenant_id (tenant_id);

-- 角色表
ALTER TABLE sys_role ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER role_id;
ALTER TABLE sys_role ADD INDEX idx_tenant_id (tenant_id);

-- 菜单表
ALTER TABLE sys_menu ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER menu_id;
ALTER TABLE sys_menu ADD INDEX idx_tenant_id (tenant_id);

-- 字典类型表
ALTER TABLE sys_dict_type ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER dict_id;
ALTER TABLE sys_dict_type ADD INDEX idx_tenant_id (tenant_id);

-- 字典数据表
ALTER TABLE sys_dict_data ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER dict_code;
ALTER TABLE sys_dict_data ADD INDEX idx_tenant_id (tenant_id);

-- 参数配置表
ALTER TABLE sys_config ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER config_id;
ALTER TABLE sys_config ADD INDEX idx_tenant_id (tenant_id);

-- 通知公告表
ALTER TABLE sys_notice ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER notice_id;
ALTER TABLE sys_notice ADD INDEX idx_tenant_id (tenant_id);

-- 通知已读表
ALTER TABLE sys_notice_read ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER read_id;
ALTER TABLE sys_notice_read ADD INDEX idx_tenant_id (tenant_id);

-- 操作日志表
ALTER TABLE sys_oper_log ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER oper_id;
ALTER TABLE sys_oper_log ADD INDEX idx_tenant_id (tenant_id);

-- 登录日志表
ALTER TABLE sys_logininfor ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER info_id;
ALTER TABLE sys_logininfor ADD INDEX idx_tenant_id (tenant_id);

-- 定时任务表
ALTER TABLE sys_job ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER job_id;
ALTER TABLE sys_job ADD INDEX idx_tenant_id (tenant_id);

-- 定时任务日志表
ALTER TABLE sys_job_log ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER job_log_id;
ALTER TABLE sys_job_log ADD INDEX idx_tenant_id (tenant_id);

-- 代码生成业务表
ALTER TABLE gen_table ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER table_id;
ALTER TABLE gen_table ADD INDEX idx_tenant_id (tenant_id);

-- 代码生成字段表
ALTER TABLE gen_table_column ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER column_id;
ALTER TABLE gen_table_column ADD INDEX idx_tenant_id (tenant_id);

-- ----------------------------
-- 4、更新现有数据归属到默认租户
-- ----------------------------
UPDATE sys_dept SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_user SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_post SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_role SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_menu SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_dict_type SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_dict_data SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_config SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_notice SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_notice_read SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_oper_log SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_logininfor SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_job SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE sys_job_log SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE gen_table SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;
UPDATE gen_table_column SET tenant_id = 1 WHERE tenant_id IS NULL OR tenant_id = 0;

-- ----------------------------
-- 5、添加租户ID非空约束（可选，建议在测试通过后执行）
-- ----------------------------
-- ALTER TABLE sys_dept MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_user MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_post MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_role MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_menu MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_dict_type MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_dict_data MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_config MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_notice MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_oper_log MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_logininfor MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_job MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE sys_job_log MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE gen_table MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
-- ALTER TABLE gen_table_column MODIFY tenant_id bigint(20) NOT NULL COMMENT '租户ID';
