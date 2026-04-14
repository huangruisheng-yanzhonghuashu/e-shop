-- ----------------------------
-- 商品管理菜单权限脚本
-- 与系统管理同一级别，永远显示在菜单的。
-- ----------------------------

-- ----------------------------
-- 1、商品管理一级菜单（与系统管理同一级别）
-- ----------------------------
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2000', '商品管理', '0', '5', 'shop', null, 1, 0, 'M', '0', '0', '', 'shopping', 'admin', sysdate(), '1', '商品管理目录');

-- ----------------------------
-- 2、选品管理二级菜单
-- ----------------------------
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2001', '选品管理', '2000', '1', 'product', 'shop/product/index', 1, 0, 'C', '0', '0', 'shop:product:list', 'shopping', 'admin', sysdate(), '1', '选品管理菜单');

-- ----------------------------
-- 3、商品分类二级菜单
-- ----------------------------
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2002', '商品分类', '2000', '2', 'category', 'shop/category/index', 1, 0, 'C', '0', '0', 'shop:category:list', 'tree', 'admin', sysdate(), '1', '商品分类菜单');

-- ----------------------------
-- 4、来源平台二级菜单
-- ----------------------------
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2003', '来源平台', '2000', '3', 'platform', 'shop/platform/index', 1, 0, 'C', '0', '0', 'shop:platform:list', 'server', 'admin', sysdate(), '1', '来源平台菜单');

-- ----------------------------
-- 5、选品管理按钮权限
-- ----------------------------
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2100', '选品查询', '2001', '1', '', '', 1, 0, 'F', '0', '0', 'shop:product:query', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2101', '选品新增', '2001', '2', '', '', 1, 0, 'F', '0', '0', 'shop:product:add', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2102', '选品修改', '2001', '3', '', '', 1, 0, 'F', '0', '0', 'shop:product:edit', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2103', '选品删除', '2001', '4', '', '', 1, 0, 'F', '0', '0', 'shop:product:remove', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2104', '选品导出', '2001', '5', '', '', 1, 0, 'F', '0', '0', 'shop:product:export', '#', 'admin', sysdate(), '1', '');

-- ----------------------------
-- 6、商品分类按钮权限
-- ----------------------------
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2110', '分类查询', '2002', '1', '', '', 1, 0, 'F', '0', '0', 'shop:category:query', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2111', '分类新增', '2002', '2', '', '', 1, 0, 'F', '0', '0', 'shop:category:add', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2112', '分类修改', '2002', '3', '', '', 1, 0, 'F', '0', '0', 'shop:category:edit', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2113', '分类删除', '2002', '4', '', '', 1, 0, 'F', '0', '0', 'shop:category:remove', '#', 'admin', sysdate(), '1', '');

-- ----------------------------
-- 7、来源平台按钮权限
-- ----------------------------
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2120', '平台查询', '2003', '1', '', '', 1, 0, 'F', '0', '0', 'shop:platform:query', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2121', '平台新增', '2003', '2', '', '', 1, 0, 'F', '0', '0', 'shop:platform:add', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2122', '平台修改', '2003', '3', '', '', 1, 0, 'F', '0', '0', 'shop:platform:edit', '#', 'admin', sysdate(), '1', '');
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, tenant_id, remark)
values('2123', '平台删除', '2003', '4', '', '', 1, 0, 'F', '0', '0', 'shop:platform:remove', '#', 'admin', sysdate(), '1', '');

-- ----------------------------
-- 8、为超级管理员分配所有商品管理菜单权限
-- ----------------------------
insert into sys_role_menu values ('1', '2000');
insert into sys_role_menu values ('1', '2001');
insert into sys_role_menu values ('1', '2002');
insert into sys_role_menu values ('1', '2003');
insert into sys_role_menu values ('1', '2100');
insert into sys_role_menu values ('1', '2101');
insert into sys_role_menu values ('1', '2102');
insert into sys_role_menu values ('1', '2103');
insert into sys_role_menu values ('1', '2104');
insert into sys_role_menu values ('1', '2110');
insert into sys_role_menu values ('1', '2111');
insert into sys_role_menu values ('1', '2112');
insert into sys_role_menu values ('1', '2113');
insert into sys_role_menu values ('1', '2120');
insert into sys_role_menu values ('1', '2121');
insert into sys_role_menu values ('1', '2122');
insert into sys_role_menu values ('1', '2123');

-- ----------------------------
-- 9、为普通角色分配商品管理查看权限
-- ----------------------------
insert into sys_role_menu values ('2', '2000');
insert into sys_role_menu values ('2', '2001');
insert into sys_role_menu values ('2', '2002');
insert into sys_role_menu values ('2', '2003');
insert into sys_role_menu values ('2', '2100');
insert into sys_role_menu values ('2', '2110');
insert into sys_role_menu values ('2', '2120');
