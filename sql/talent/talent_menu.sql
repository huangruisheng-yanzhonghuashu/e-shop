-- ----------------------------
-- 达人管理菜单权限脚本
-- 与系统管理、商品管理、数据中心同一级别的独立菜单
-- ----------------------------

-- ----------------------------
-- 0、先删除已存在的达人相关菜单（避免重复插入冲突）
-- ----------------------------
delete from sys_menu where menu_id in ('5000','5001','5002','5003','5100','5101','5102','5103','5104','5110','5111','5112','5113','5120','5121','5122','5123','5124','5125');
delete from sys_role_menu where menu_id in ('5000','5001','5002','5003','5100','5101','5102','5103','5104','5110','5111','5112','5113','5120','5121','5122','5123','5124','5125');

-- ----------------------------
-- 1、达人管理一级菜单（与系统管理、商品管理、数据中心同一级别）
-- ----------------------------
insert into sys_menu values('5000', '达人管理', '0', '8', 'talent', null, '', '', 1, 0, 'M', '0', '0', '', 'user', 'admin', sysdate(), '', null, '达人管理目录');

-- ----------------------------
-- 2、达人列表二级菜单
-- ----------------------------
insert into sys_menu values('5001', '达人列表', '5000', '1', 'list', 'talent/index', '', '', 1, 0, 'C', '0', '0', 'talent:list:list', 'user', 'admin', sysdate(), '', null, '达人列表页面');

-- ----------------------------
-- 3、选品管理二级菜单
-- ----------------------------
insert into sys_menu values('5002', '选品管理', '5000', '2', 'product', 'talent/product', '', '', 1, 0, 'C', '0', '0', 'talent:product:list', 'shopping', 'admin', sysdate(), '', null, '选品管理页面');

-- ----------------------------
-- 4、订单管理二级菜单
-- ----------------------------
insert into sys_menu values('5003', '订单管理', '5000', '3', 'order', 'talent/order', '', '', 1, 0, 'C', '0', '0', 'talent:order:list', 'clipboard', 'admin', sysdate(), '', null, '订单管理页面');

-- ----------------------------
-- 5、达人列表按钮权限
-- ----------------------------
insert into sys_menu values('5100', '达人查询', '5001', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5101', '达人新增', '5001', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5102', '达人修改', '5001', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5103', '达人删除', '5001', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5104', '达人导出', '5001', '5', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:export', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 6、选品管理按钮权限
-- ----------------------------
insert into sys_menu values('5110', '选品查询', '5002', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:product:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5111', '选品新增', '5002', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:product:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5112', '选品修改', '5002', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:product:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5113', '选品删除', '5002', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:product:remove', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 7、订单管理按钮权限
-- ----------------------------
insert into sys_menu values('5120', '订单查询', '5003', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5121', '订单新增', '5003', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5122', '订单修改', '5003', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5123', '订单删除', '5003', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5124', '订单导出', '5003', '5', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5125', '订单结算', '5003', '6', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:settle', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 8、为超级管理员分配所有达人管理菜单权限
-- ----------------------------
insert into sys_role_menu values ('1', '5000');
insert into sys_role_menu values ('1', '5001');
insert into sys_role_menu values ('1', '5002');
insert into sys_role_menu values ('1', '5003');
insert into sys_role_menu values ('1', '5100');
insert into sys_role_menu values ('1', '5101');
insert into sys_role_menu values ('1', '5102');
insert into sys_role_menu values ('1', '5103');
insert into sys_role_menu values ('1', '5104');
insert into sys_role_menu values ('1', '5110');
insert into sys_role_menu values ('1', '5111');
insert into sys_role_menu values ('1', '5112');
insert into sys_role_menu values ('1', '5113');
insert into sys_role_menu values ('1', '5120');
insert into sys_role_menu values ('1', '5121');
insert into sys_role_menu values ('1', '5122');
insert into sys_role_menu values ('1', '5123');
insert into sys_role_menu values ('1', '5124');
insert into sys_role_menu values ('1', '5125');

-- ----------------------------
-- 9、为普通角色分配达人管理查看权限
-- ----------------------------
insert into sys_role_menu values ('2', '5000');
insert into sys_role_menu values ('2', '5001');
insert into sys_role_menu values ('2', '5002');
insert into sys_role_menu values ('2', '5003');
insert into sys_role_menu values ('2', '5100');
insert into sys_role_menu values ('2', '5110');
insert into sys_role_menu values ('2', '5120');
