-- ----------------------------
-- 达人管理菜单权限脚本（Tab切换模式）
-- 与系统管理、商品管理、数据中心同一级别的独立菜单
-- 达人列表、选品管理、订单管理使用Tab在同一页面内切换
-- ----------------------------

-- ----------------------------
-- 0、先删除已存在的达人相关菜单（避免重复插入冲突）
-- ----------------------------
delete from sys_menu where menu_id in ('5000','5100','5101','5102','5103','5104','5110','5111','5112','5113','5120','5121','5122','5123','5124','5125');
delete from sys_role_menu where menu_id in ('5000','5100','5101','5102','5103','5104','5110','5111','5112','5113','5120','5121','5122','5123','5124','5125');

-- ----------------------------
-- 1、达人管理一级菜单（无子菜单，页面内使用Tab切换）
-- ----------------------------
insert into sys_menu values('5000', '达人管理', '0', '8', 'talent', 'talent/index', '', '', 1, 0, 'C', '0', '0', 'talent:list:list', 'user', 'admin', sysdate(), '', null, '达人管理页面（Tab切换：达人列表、选品管理、订单管理）');

-- ----------------------------
-- 2、达人列表按钮权限（Tab：达人列表）
-- ----------------------------
insert into sys_menu values('5100', '达人查询', '5000', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5101', '达人新增', '5000', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5102', '达人修改', '5000', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5103', '达人删除', '5000', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5104', '达人导出', '5000', '5', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:list:export', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 3、选品管理按钮权限（Tab：选品管理）
-- ----------------------------
insert into sys_menu values('5110', '选品查询', '5000', '6', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:product:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5111', '选品新增', '5000', '7', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:product:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5112', '选品修改', '5000', '8', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:product:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5113', '选品删除', '5000', '9', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:product:remove', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 4、订单管理按钮权限（Tab：订单管理）
-- ----------------------------
insert into sys_menu values('5120', '订单查询', '5000', '10', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5121', '订单新增', '5000', '11', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5122', '订单修改', '5000', '12', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5123', '订单删除', '5000', '13', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5124', '订单导出', '5000', '14', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('5125', '订单结算', '5000', '15', '', '', '', '', 1, 0, 'F', '0', '0', 'talent:order:settle', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 5、为超级管理员分配所有达人管理权限
-- ----------------------------
insert into sys_role_menu values ('1', '5000');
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
-- 6、为普通角色分配达人管理查看权限
-- ----------------------------
insert into sys_role_menu values ('2', '5000');
insert into sys_role_menu values ('2', '5100');
insert into sys_role_menu values ('2', '5110');
insert into sys_role_menu values ('2', '5120');
