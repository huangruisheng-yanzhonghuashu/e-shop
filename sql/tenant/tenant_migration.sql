-- ========================================================
-- 多租户数据库迁移脚本
-- 版本: 1.0
-- 说明: 为现有表添加租户支持
-- ========================================================

-- ========================================================
-- 第一步: 创建租户信息表
-- ========================================================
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
    UNIQUE KEY uk_tenant_code (tenant_code),
    KEY idx_status (status)
) ENGINE=InnoDB COMMENT='租户信息表';

-- 初始化默认租户
INSERT INTO sys_tenant (tenant_id, tenant_name, tenant_code, status, create_time) 
VALUES (1, '默认租户', 'default', '0', NOW());

-- 初始化超级管理员租户（tenant_id = 0 表示超级管理员，可查看所有租户数据）
INSERT INTO sys_tenant (tenant_id, tenant_name, tenant_code, status, create_time) 
VALUES (0, '超级管理员', 'super_admin', '0', NOW());

-- ========================================================
-- 第二步: 为系统表添加 tenant_id 字段
-- ========================================================

-- 1. 部门表 sys_dept
ALTER TABLE sys_dept 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER dept_id,
ADD KEY idx_tenant_id (tenant_id);

-- 2. 用户表 sys_user
ALTER TABLE sys_user 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER user_id,
ADD KEY idx_tenant_id (tenant_id);

-- 3. 岗位表 sys_post
ALTER TABLE sys_post 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER post_id,
ADD KEY idx_tenant_id (tenant_id);

-- 4. 角色表 sys_role
ALTER TABLE sys_role 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER role_id,
ADD KEY idx_tenant_id (tenant_id);

-- 5. 菜单表 sys_menu
ALTER TABLE sys_menu 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER menu_id,
ADD KEY idx_tenant_id (tenant_id);

-- 6. 字典类型表 sys_dict_type
ALTER TABLE sys_dict_type 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER dict_id,
ADD KEY idx_tenant_id (tenant_id);

-- 7. 字典数据表 sys_dict_data
ALTER TABLE sys_dict_data 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER dict_code,
ADD KEY idx_tenant_id (tenant_id);

-- 8. 参数配置表 sys_config
ALTER TABLE sys_config 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER config_id,
ADD KEY idx_tenant_id (tenant_id);

-- 9. 通知公告表 sys_notice
ALTER TABLE sys_notice 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER notice_id,
ADD KEY idx_tenant_id (tenant_id);

-- 10. 操作日志表 sys_oper_log
ALTER TABLE sys_oper_log 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER oper_id,
ADD KEY idx_tenant_id (tenant_id);

-- 11. 登录日志表 sys_logininfor
ALTER TABLE sys_logininfor 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER info_id,
ADD KEY idx_tenant_id (tenant_id);

-- 12. 定时任务表 sys_job
ALTER TABLE sys_job 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER job_id,
ADD KEY idx_tenant_id (tenant_id);

-- 13. 定时任务日志表 sys_job_log
ALTER TABLE sys_job_log 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER job_log_id,
ADD KEY idx_tenant_id (tenant_id);

-- 14. 用户角色关联表 sys_user_role
ALTER TABLE sys_user_role 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' FIRST,
ADD KEY idx_tenant_id (tenant_id);

-- 15. 角色菜单关联表 sys_role_menu
ALTER TABLE sys_role_menu 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' FIRST,
ADD KEY idx_tenant_id (tenant_id);

-- 16. 用户岗位关联表 sys_user_post
ALTER TABLE sys_user_post 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' FIRST,
ADD KEY idx_tenant_id (tenant_id);

-- 17. 角色部门关联表 sys_role_dept
ALTER TABLE sys_role_dept 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' FIRST,
ADD KEY idx_tenant_id (tenant_id);

-- 18. 代码生成业务表 gen_table
ALTER TABLE gen_table 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER table_id,
ADD KEY idx_tenant_id (tenant_id);

-- 19. 代码生成字段表 gen_table_column
ALTER TABLE gen_table_column 
ADD COLUMN tenant_id bigint(20) DEFAULT 1 COMMENT '租户ID' AFTER column_id,
ADD KEY idx_tenant_id (tenant_id);

-- ========================================================
-- 第三步: 更新现有数据的租户ID为默认租户(1)
-- ========================================================

UPDATE sys_dept SET tenant_id = 1;
UPDATE sys_user SET tenant_id = 1;
UPDATE sys_post SET tenant_id = 1;
UPDATE sys_role SET tenant_id = 1;
UPDATE sys_menu SET tenant_id = 1;
UPDATE sys_dict_type SET tenant_id = 1;
UPDATE sys_dict_data SET tenant_id = 1;
UPDATE sys_config SET tenant_id = 1;
UPDATE sys_notice SET tenant_id = 1;
UPDATE sys_oper_log SET tenant_id = 1;
UPDATE sys_logininfor SET tenant_id = 1;
UPDATE sys_job SET tenant_id = 1;
UPDATE sys_job_log SET tenant_id = 1;
UPDATE sys_user_role SET tenant_id = 1;
UPDATE sys_role_menu SET tenant_id = 1;
UPDATE sys_user_post SET tenant_id = 1;
UPDATE sys_role_dept SET tenant_id = 1;
UPDATE gen_table SET tenant_id = 1;
UPDATE gen_table_column SET tenant_id = 1;

-- ========================================================
-- 第四步: 添加租户管理菜单
-- ========================================================
-- ----------------------------
delete from sys_menu where menu_id in ('200','2000','2001','2002','2003','2004');
delete from sys_role_menu where menu_id in ('200','2000','2001','2002','2003','2004');
-- 添加租户管理菜单（在系统管理下）
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES (200, '租户管理', 1, 10, 'tenant', 'system/tenant/index', '', '', 1, 0, 'C', '0', '0', 'system:tenant:list', 'tenant', 'admin', NOW(), '', NULL, '租户管理菜单');

-- 租户管理按钮权限
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES 
(2000, '租户查询', 200, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:query', '#', 'admin', NOW(), '', NULL, ''),
(2001, '租户新增', 200, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:add', '#', 'admin', NOW(), '', NULL, ''),
(2002, '租户修改', 200, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:edit', '#', 'admin', NOW(), '', NULL, ''),
(2003, '租户删除', 200, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:remove', '#', 'admin', NOW(), '', NULL, ''),
(2004, '租户导出', 200, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:export', '#', 'admin', NOW(), '', NULL, '');

-- 为超级管理员角色添加租户管理权限
INSERT INTO sys_role_menu (tenant_id, role_id, menu_id) VALUES (1, 1, 200);
INSERT INTO sys_role_menu (tenant_id, role_id, menu_id) VALUES (1, 1, 2000);
INSERT INTO sys_role_menu (tenant_id, role_id, menu_id) VALUES (1, 1, 2001);
INSERT INTO sys_role_menu (tenant_id, role_id, menu_id) VALUES (1, 1, 2002);
INSERT INTO sys_role_menu (tenant_id, role_id, menu_id) VALUES (1, 1, 2003);
INSERT INTO sys_role_menu (tenant_id, role_id, menu_id) VALUES (1, 1, 2004);

-- ========================================================
-- 第五步: 修改 admin 用户为超级管理员租户
-- ========================================================

-- 将 admin 用户设置为超级管理员（tenant_id = 0）
UPDATE sys_user SET tenant_id = 0 WHERE user_id = 1;

-- ========================================================
-- 第六步: 添加复合索引优化查询性能
-- ========================================================

-- 为常用查询添加复合索引
ALTER TABLE sys_user ADD KEY idx_tenant_status (tenant_id, status);
ALTER TABLE sys_dept ADD KEY idx_tenant_status (tenant_id, status);
ALTER TABLE sys_role ADD KEY idx_tenant_status (tenant_id, status);
ALTER TABLE sys_menu ADD KEY idx_tenant_status (tenant_id, status);
ALTER TABLE sys_post ADD KEY idx_tenant_status (tenant_id, status);
ALTER TABLE sys_dict_type ADD KEY idx_tenant_status (tenant_id, status);
ALTER TABLE sys_dict_data ADD KEY idx_tenant_status (tenant_id, status);

-- ========================================================
-- 第七步: 验证迁移结果
-- ========================================================

-- 检查各表的 tenant_id 字段
SELECT 
    table_name,
    column_name,
    column_default,
    is_nullable
FROM information_schema.columns 
WHERE table_schema = DATABASE() 
AND column_name = 'tenant_id'
ORDER BY table_name;

-- 检查租户数据分布
SELECT 'sys_user' as table_name, COUNT(*) as total, tenant_id FROM sys_user GROUP BY tenant_id
UNION ALL
SELECT 'sys_dept', COUNT(*), tenant_id FROM sys_dept GROUP BY tenant_id
UNION ALL
SELECT 'sys_role', COUNT(*), tenant_id FROM sys_role GROUP BY tenant_id
UNION ALL
SELECT 'sys_menu', COUNT(*), tenant_id FROM sys_menu GROUP BY tenant_id;

-- ========================================================
-- 迁移完成
-- ========================================================
