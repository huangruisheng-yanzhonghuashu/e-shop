-- ----------------------------
-- 视频素材中心菜单权限脚本
-- 与系统管理、商品管理同一级别的独立菜单
-- ----------------------------

-- ----------------------------
-- 1、视频素材中心一级菜单（与系统管理、商品管理同一级别）
-- ----------------------------
insert into sys_menu values('3000', '素材中心', '0', '6', 'video', null, '', '', 1, 0, 'M', '0', '0', '', 'video', 'admin', sysdate(), '', null, '视频素材中心目录');

-- ----------------------------
-- 2、素材库二级菜单
-- ----------------------------
insert into sys_menu values('3001', '素材库', '3000', '1', 'material', 'shop/video/material/index', '', '', 1, 0, 'C', '0', '0', 'video:material:list', 'image', 'admin', sysdate(), '', null, '素材库菜单');

-- ----------------------------
-- 3、模板管理二级菜单
-- ----------------------------
insert into sys_menu values('3002', '模板管理', '3000', '2', 'template', 'shop/video/template/index', '', '', 1, 0, 'C', '0', '0', 'video:template:list', 'documentation', 'admin', sysdate(), '', null, '模板管理菜单');

-- ----------------------------
-- 4、生成视频二级菜单
-- ----------------------------
insert into sys_menu values('3003', '生成视频', '3000', '3', 'generated', 'shop/video/generated/index', '', '', 1, 0, 'C', '0', '0', 'video:generated:list', 'video', 'admin', sysdate(), '', null, '生成视频菜单');

-- ----------------------------
-- 5、素材库按钮权限
-- ----------------------------
insert into sys_menu values('3100', '素材查询', '3001', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'video:material:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3101', '素材新增', '3001', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'video:material:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3102', '素材修改', '3001', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'video:material:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3103', '素材删除', '3001', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'video:material:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3104', '素材导出', '3001', '5', '', '', '', '', 1, 0, 'F', '0', '0', 'video:material:export', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 6、模板管理按钮权限
-- ----------------------------
insert into sys_menu values('3110', '模板查询', '3002', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'video:template:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3111', '模板新增', '3002', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'video:template:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3112', '模板修改', '3002', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'video:template:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3113', '模板删除', '3002', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'video:template:remove', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 7、生成视频按钮权限
-- ----------------------------
insert into sys_menu values('3120', '视频查询', '3003', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'video:generated:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3121', '视频删除', '3003', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'video:generated:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3122', '视频导入', '3003', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'video:generated:import', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3123', 'AI分镜生成', '3003', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'video:generated:shot', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3124', 'AI脚本生成', '3003', '5', '', '', '', '', 1, 0, 'F', '0', '0', 'video:generated:script', '#', 'admin', sysdate(), '', null, '');

-- ----------------------------
-- 8、为超级管理员分配所有视频素材中心菜单权限
-- ----------------------------
insert into sys_role_menu values ('1', '3000');
insert into sys_role_menu values ('1', '3001');
insert into sys_role_menu values ('1', '3002');
insert into sys_role_menu values ('1', '3003');
insert into sys_role_menu values ('1', '3100');
insert into sys_role_menu values ('1', '3101');
insert into sys_role_menu values ('1', '3102');
insert into sys_role_menu values ('1', '3103');
insert into sys_role_menu values ('1', '3104');
insert into sys_role_menu values ('1', '3110');
insert into sys_role_menu values ('1', '3111');
insert into sys_role_menu values ('1', '3112');
insert into sys_role_menu values ('1', '3113');
insert into sys_role_menu values ('1', '3120');
insert into sys_role_menu values ('1', '3121');
insert into sys_role_menu values ('1', '3122');
insert into sys_role_menu values ('1', '3123');
insert into sys_role_menu values ('1', '3124');

-- ----------------------------
-- 9、为普通角色分配视频素材中心查看权限
-- ----------------------------
insert into sys_role_menu values ('2', '3000');
insert into sys_role_menu values ('2', '3001');
insert into sys_role_menu values ('2', '3002');
insert into sys_role_menu values ('2', '3003');
insert into sys_role_menu values ('2', '3100');
insert into sys_role_menu values ('2', '3110');
insert into sys_role_menu values ('2', '3120');


