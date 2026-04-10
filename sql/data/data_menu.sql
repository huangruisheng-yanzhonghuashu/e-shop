-- ----------------------------
-- 投放数据分析菜单权限脚本
-- 与素材中心同一级别的一级菜单
-- ----------------------------

-- ----------------------------
-- 1、投放数据分析一级菜单（与素材中心同一级别）
-- ----------------------------
insert into sys_menu values('4000', '数据中心', '0', '7', 'data', null, '', '', 1, 0, 'M', '0', '0', '', 'chart', 'admin', sysdate(), '', null, '数据中心目录');

-- ----------------------------
-- 2、投放数据分析二级菜单
-- ----------------------------
insert into sys_menu values('4001', '投放数据', '4000', '1', 'analysis', 'shop/analysis/index', '', '', 1, 0, 'C', '0', '0', 'data:analysis:list', 'chart', 'admin', sysdate(), '', null, '投放数据分析菜单');

-- ----------------------------
-- 3、投放数据分析按钮权限
-- ----------------------------
insert into sys_menu values('4100', '数据查询', '4001', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'data:analysis:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('4101', '数据导出', '4001', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'data:analysis:export', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 4、为超级管理员分配数据中心菜单权限
-- ----------------------------
insert into sys_role_menu values ('1', '4000');
insert into sys_role_menu values ('1', '4001');
insert into sys_role_menu values ('1', '4100');
insert into sys_role_menu values ('1', '4101');

-- ----------------------------
-- 5、为普通角色分配数据中心查看权限
-- ----------------------------
insert into sys_role_menu values ('2', '4000');
insert into sys_role_menu values ('2', '4001');
insert into sys_role_menu values ('2', '4100');
