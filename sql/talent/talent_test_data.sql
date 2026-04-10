-- ----------------------------
-- 达人管理模块测试数据
-- ----------------------------

-- 清理已有测试数据（保留ID 100-199范围给测试数据）
delete from shop_talent_order where order_id between 100 and 199;
delete from shop_talent_product where id between 100 and 199;
delete from shop_talent where talent_id between 100 and 199;

-- ----------------------------
-- 1、达人信息测试数据
-- ----------------------------
insert into shop_talent (talent_id, talent_name, platform_type, platform_account, account_name, fans_count, level, commission_rate, contact_name, contact_phone, contact_wechat, status, del_flag, create_by, create_time, remark) values
(100, '小美穿搭日记', 'douyin', 'dymeixia', '小美穿搭日记', 1250000, 'svip', 15.00, '张美', '13800138001', 'zhangmei01', '0', '0', 'admin', sysdate(), '抖音头部穿搭达人，粉丝125万'),
(101, '科技测评君', 'douyin', 'keji_pj', '科技测评君', 860000, 'vip', 12.00, '李科', '13800138002', 'likeji2024', '0', '0', 'admin', sysdate(), '专注3C数码测评'),
(102, '快手美食王', 'kuaishou', 'ksmeishi', '快手美食王', 2300000, 'svip', 18.00, '王厨', '13800138003', 'wangchu88', '0', '0', 'admin', sysdate(), '快手美食领域TOP10'),
(103, '小红美妆博主', 'xiaohongshu', 'xhsmeizhuang', '小红美妆博主', 450000, 'vip', 10.00, '陈红', '13800138004', 'chenhong666', '0', '0', 'admin', sysdate(), '小红书美妆种草达人'),
(104, '数码好物推荐', 'douyin', 'smhaowu', '数码好物推荐', 320000, 'normal', 8.00, '刘数', '13800138005', 'liushu2024', '1', '0', 'admin', sysdate(), '新晋数码推荐账号，已停用'),
(105, '生活家小李', 'kuaishou', 'shxlife', '生活家小李', 180000, 'normal', 8.00, '李生', '13800138006', 'lisheng99', '0', '0', 'admin', sysdate(), '生活好物分享达人');

-- ----------------------------
-- 2、达人选品关联测试数据
-- ----------------------------
-- 假设商品库中有以下商品ID：1-6
insert into shop_talent_product (id, talent_id, product_id, custom_price, custom_commission, promote_status, promote_start_time, promote_end_time, sales_count, del_flag, create_by, create_time, remark) values
(100, 100, 1, 99.00, 20.00, '0', sysdate()-30, sysdate()+30, 1250, '0', 'admin', sysdate()-30, '小美专属-夏季连衣裙'),
(101, 100, 2, 199.00, 25.00, '0', sysdate()-20, sysdate()+40, 890, '0', 'admin', sysdate()-20, '小美专属-时尚女包'),
(102, 101, 3, null, 15.00, '0', sysdate()-15, sysdate()+45, 2100, '0', 'admin', sysdate()-15, '科技君推荐-无线耳机'),
(103, 101, 4, 299.00, null, '1', sysdate()-10, sysdate()+20, 560, '0', 'admin', sysdate()-10, '科技君推荐-智能手表（已暂停）'),
(104, 102, 5, 59.00, 12.00, '0', sysdate()-25, sysdate()+35, 3400, '0', 'admin', sysdate()-25, '美食王推荐-厨房神器'),
(105, 102, 6, null, null, '2', sysdate()-60, sysdate()-1, 1500, '0', 'admin', sysdate()-60, '美食王推荐-餐具套装（已结束）'),
(106, 103, 1, 89.00, 18.00, '0', sysdate()-20, sysdate()+40, 680, '0', 'admin', sysdate()-20, '美妆博主-连衣裙推荐'),
(107, 103, 2, 179.00, 22.00, '0', sysdate()-5, sysdate()+55, 320, '0', 'admin', sysdate()-5, '美妆博主-搭配女包');

-- ----------------------------
-- 3、达人带货订单测试数据
-- ----------------------------
insert into shop_talent_order (order_id, order_no, talent_id, talent_name, product_id, product_name, platform_order_id, order_amount, commission_amount, commission_rate, order_status, order_time, settle_time, del_flag, create_by, create_time, remark) values
(100, 'TD202401010001', 100, '小美穿搭日记', 1, '夏季新款连衣裙', 'DY202401010001', 99.00, 19.80, 20.00, '1', sysdate()-10, sysdate()-2, '0', 'system', sysdate()-10, '已结算订单'),
(101, 'TD202401010002', 100, '小美穿搭日记', 1, '夏季新款连衣裙', 'DY202401010002', 99.00, 19.80, 20.00, '1', sysdate()-9, sysdate()-1, '0', 'system', sysdate()-9, '已结算订单'),
(102, 'TD202401010003', 100, '小美穿搭日记', 2, '时尚单肩女包', 'DY202401010003', 199.00, 49.75, 25.00, '0', sysdate()-5, null, '0', 'system', sysdate()-5, '待结算订单'),
(103, 'TD202401010004', 101, '科技测评君', 3, '无线降噪蓝牙耳机', 'DY202401010004', 299.00, 44.85, 15.00, '1', sysdate()-15, sysdate()-5, '0', 'system', sysdate()-15, '已结算订单'),
(104, 'TD202401010005', 101, '科技测评君', 3, '无线降噪蓝牙耳机', 'DY202401010005', 299.00, 44.85, 15.00, '0', sysdate()-3, null, '0', 'system', sysdate()-3, '待结算订单'),
(105, 'TD202401010006', 101, '科技测评君', 4, '智能运动手表', 'DY202401010006', 599.00, 59.90, 10.00, '2', sysdate()-20, null, '0', 'system', sysdate()-20, '已退款订单'),
(106, 'TD202401010007', 102, '快手美食王', 5, '多功能切菜神器', 'KS202401010001', 59.00, 7.08, 12.00, '1', sysdate()-25, sysdate()-10, '0', 'system', sysdate()-25, '已结算订单'),
(107, 'TD202401010008', 102, '快手美食王', 5, '多功能切菜神器', 'KS202401010002', 59.00, 7.08, 12.00, '1', sysdate()-22, sysdate()-8, '0', 'system', sysdate()-22, '已结算订单'),
(108, 'TD202401010009', 102, '快手美食王', 5, '多功能切菜神器', 'KS202401010003', 59.00, 7.08, 12.00, '0', sysdate()-2, null, '0', 'system', sysdate()-2, '待结算订单'),
(109, 'TD202401010010', 103, '小红美妆博主', 1, '夏季新款连衣裙', 'XHS202401010001', 89.00, 16.02, 18.00, '1', sysdate()-18, sysdate()-3, '0', 'system', sysdate()-18, '已结算订单'),
(110, 'TD202401010011', 103, '小红美妆博主', 2, '时尚单肩女包', 'XHS202401010002', 179.00, 39.38, 22.00, '0', sysdate()-4, null, '0', 'system', sysdate()-4, '待结算订单'),
(111, 'TD202401010012', 105, '生活家小李', 5, '多功能切菜神器', 'KS202401010004', 59.00, 4.72, 8.00, '1', sysdate()-30, sysdate()-15, '0', 'system', sysdate()-30, '已结算订单'),
(112, 'TD202401010013', 100, '小美穿搭日记', 1, '夏季新款连衣裙', 'DY202401010007', 99.00, 19.80, 20.00, '0', sysdate()-1, null, '0', 'system', sysdate()-1, '最新待结算订单');

-- ----------------------------
-- 测试数据统计
-- ----------------------------
-- 达人：6位（2位顶级/2位优质/2位普通，1位停用）
-- 选品：8条（5条推广中/1条已暂停/2条已结束）
-- 订单：13条（7条已结算/4条待结算/2条已退款）
