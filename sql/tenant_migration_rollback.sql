-- ========================================================
-- 多租户数据库迁移回滚脚本
-- 版本: 1.0
-- 说明: 回滚多租户迁移，删除 tenant_id 字段
-- 警告: 此操作会删除所有租户相关数据，请谨慎使用！
-- ========================================================

-- ========================================================
-- 第一步: 删除租户管理菜单
-- ========================================================
DELETE FROM sys_role_menu WHERE menu_id IN (200, 2000, 2001, 2002, 2003, 2004);
DELETE FROM sys_menu WHERE menu_id IN (200, 2000, 2001, 2002, 2003, 2004);

-- ========================================================
-- 第二步: 删除 sys_tenant 表
-- ========================================================
DROP TABLE IF EXISTS sys_tenant;

-- ========================================================
-- 第三步: 删除所有表的 tenant_id 字段
-- ========================================================

-- 1. 部门表 sys_dept
ALTER TABLE sys_dept DROP COLUMN tenant_id, DROP KEY idx_tenant_id, DROP KEY idx_tenant_status;

-- 2. 用户表 sys_user
ALTER TABLE sys_user DROP COLUMN tenant_id, DROP KEY idx_tenant_id, DROP KEY idx_tenant_status;

-- 3. 岗位表 sys_post
ALTER TABLE sys_post DROP COLUMN tenant_id, DROP KEY idx_tenant_id, DROP KEY idx_tenant_status;

-- 4. 角色表 sys_role
ALTER TABLE sys_role DROP COLUMN tenant_id, DROP KEY idx_tenant_id, DROP KEY idx_tenant_status;

-- 5. 菜单表 sys_menu
ALTER TABLE sys_menu DROP COLUMN tenant_id, DROP KEY idx_tenant_id, DROP KEY idx_tenant_status;

-- 6. 字典类型表 sys_dict_type
ALTER TABLE sys_dict_type DROP COLUMN tenant_id, DROP KEY idx_tenant_id, DROP KEY idx_tenant_status;

-- 7. 字典数据表 sys_dict_data
ALTER TABLE sys_dict_data DROP COLUMN tenant_id, DROP KEY idx_tenant_id, DROP KEY idx_tenant_status;

-- 8. 参数配置表 sys_config
ALTER TABLE sys_config DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 9. 通知公告表 sys_notice
ALTER TABLE sys_notice DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 10. 操作日志表 sys_oper_log
ALTER TABLE sys_oper_log DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 11. 登录日志表 sys_logininfor
ALTER TABLE sys_logininfor DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 12. 定时任务表 sys_job
ALTER TABLE sys_job DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 13. 定时任务日志表 sys_job_log
ALTER TABLE sys_job_log DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 14. 用户角色关联表 sys_user_role
ALTER TABLE sys_user_role DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 15. 角色菜单关联表 sys_role_menu
ALTER TABLE sys_role_menu DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 16. 用户岗位关联表 sys_user_post
ALTER TABLE sys_user_post DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 17. 角色部门关联表 sys_role_dept
ALTER TABLE sys_role_dept DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 18. 代码生成业务表 gen_table
ALTER TABLE gen_table DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- 19. 代码生成字段表 gen_table_column
ALTER TABLE gen_table_column DROP COLUMN tenant_id, DROP KEY idx_tenant_id;

-- ========================================================
-- 回滚完成
-- ========================================================
