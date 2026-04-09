-- ----------------------------
-- 选品管理模块数据库脚本
-- ----------------------------

-- ----------------------------
-- 1、商品分类表
-- ----------------------------
drop table if exists shop_product_category;
create table shop_product_category (
  category_id       bigint(20)      not null auto_increment    comment '分类ID',
  category_name     varchar(50)     not null                   comment '分类名称',
  category_code     varchar(50)     not null                   comment '分类编码',
  parent_id         bigint(20)      default 0                  comment '父分类ID',
  order_num         int(4)          default 0                  comment '显示顺序',
  icon              varchar(100)    default ''                 comment '图标',
  status            char(1)         default '0'                comment '状态（0正常 1停用）',
  del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default ''                 comment '备注',
  primary key (category_id),
  unique key uk_category_code (category_code),
  key idx_parent_id (parent_id)
) engine=innodb auto_increment=100 comment = '商品分类表';

-- 初始化商品分类数据
insert into shop_product_category values(100, '数码', 'digital',   0, 1, '', '0', '0', 'admin', sysdate(), '', null, '数码产品');
insert into shop_product_category values(101, '家居', 'home',      0, 2, '', '0', '0', 'admin', sysdate(), '', null, '家居用品');
insert into shop_product_category values(102, '美妆', 'beauty',    0, 3, '', '0', '0', 'admin', sysdate(), '', null, '美妆护肤');
insert into shop_product_category values(103, '家电', 'appliance', 0, 4, '', '0', '0', 'admin', sysdate(), '', null, '家用电器');
insert into shop_product_category values(104, '服饰', 'clothing',  0, 5, '', '0', '0', 'admin', sysdate(), '', null, '服装配饰');
insert into shop_product_category values(105, '食品', 'food',      0, 6, '', '0', '0', 'admin', sysdate(), '', null, '食品饮料');
insert into shop_product_category values(106, '母婴', 'baby',      0, 7, '', '0', '0', 'admin', sysdate(), '', null, '母婴用品');
insert into shop_product_category values(107, '运动', 'sports',    0, 8, '', '0', '0', 'admin', sysdate(), '', null, '运动户外');

-- ----------------------------
-- 2、商品来源平台表
-- ----------------------------
drop table if exists shop_product_platform;
create table shop_product_platform (
  platform_id       bigint(20)      not null auto_increment    comment '平台ID',
  platform_name     varchar(50)     not null                   comment '平台名称',
  platform_code     varchar(50)     not null                   comment '平台编码',
  logo_url          varchar(200)    default ''                 comment '平台Logo',
  api_url           varchar(200)    default ''                 comment 'API地址',
  order_num         int(4)          default 0                  comment '显示顺序',
  status            char(1)         default '0'                comment '状态（0正常 1停用）',
  del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default ''                 comment '备注',
  primary key (platform_id),
  unique key uk_platform_code (platform_code)
) engine=innodb auto_increment=100 comment = '商品来源平台表';

-- 初始化商品来源平台数据
insert into shop_product_platform values(100, '巨量千川', 'qianchuan', '', '', 1, '0', '0', 'admin', sysdate(), '', null, '巨量千川平台');
insert into shop_product_platform values(101, '抖音小店', 'douyin',    '', '', 2, '0', '0', 'admin', sysdate(), '', null, '抖音小店');
insert into shop_product_platform values(102, '淘宝联盟', 'taobao',    '', '', 3, '0', '0', 'admin', sysdate(), '', null, '淘宝联盟');
insert into shop_product_platform values(103, '京东联盟', 'jd',        '', '', 4, '0', '0', 'admin', sysdate(), '', null, '京东联盟');
insert into shop_product_platform values(104, '拼多多',   'pdd',       '', '', 5, '0', '0', 'admin', sysdate(), '', null, '拼多多');

-- ----------------------------
-- 3、选品信息表
-- ----------------------------
drop table if exists shop_product;
create table shop_product (
  product_id        bigint(20)      not null auto_increment    comment '商品ID',
  product_name      varchar(200)    not null                   comment '商品名称',
  category_id       bigint(20)      default null               comment '商品分类ID',
  category_name     varchar(50)     default ''                 comment '商品分类名称（冗余）',
  commission_rate   decimal(5,2)    default 0.00               comment '佣金比例(%)',
  increase_rate_3d  decimal(5,2)    default 0.00               comment '近3天涨幅(%)',
  increase_rate_7d  decimal(5,2)    default 0.00               comment '近7天涨幅(%)',
  increase_rate_15d decimal(5,2)    default 0.00               comment '近15天涨幅(%)',
  platform_id       bigint(20)      default null               comment '来源平台ID',
  platform_name     varchar(50)     default ''                 comment '来源平台名称（冗余）',
  platform_product_id varchar(100)  default ''                 comment '平台商品ID',
  product_url       varchar(500)    default ''                 comment '商品链接',
  image_url         varchar(500)    default ''                 comment '商品主图URL',
  original_price    decimal(10,2)   default 0.00               comment '原价',
  current_price     decimal(10,2)   default 0.00               comment '现价',
  sales_count       int(11)         default 0                  comment '销量',
  status            char(1)         default '0'                comment '状态（0活跃 1停用）',
  del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
  remark            varchar(500)    default ''                 comment '备注',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  primary key (product_id),
  key idx_category_id (category_id),
  key idx_platform_id (platform_id),
  key idx_status (status)
) engine=innodb auto_increment=100 comment = '选品信息表';

-- ----------------------------
-- 初始化-选品数据
-- ----------------------------
insert into shop_product values(
  100, '智能降噪蓝牙耳机', 100, '数码', 38.50, 22.30, 35.60, 48.20, 100, '巨量千川', 'PDD123456', 
  'https://example.com/product/1', 'https://example.com/img/1.jpg', 
  299.00, 199.00, 12580, '0', '0', '高品质降噪耳机',
  'admin', sysdate(), '', null
);

insert into shop_product values(
  101, '便携折叠按摩椅', 101, '家居', 42.00, 18.50, 28.30, 42.10, 100, '巨量千川', 'PDD123457', 
  'https://example.com/product/2', 'https://example.com/img/2.jpg', 
  1999.00, 1299.00, 3680, '0', '0', '家用便携按摩椅',
  'admin', sysdate(), '', null
);

insert into shop_product values(
  102, '抗初老精华套装', 102, '美妆', 35.00, 25.80, 42.50, 58.30, 100, '巨量千川', 'PDD123458', 
  'https://example.com/product/3', 'https://example.com/img/3.jpg', 
  599.00, 399.00, 8960, '0', '0', '护肤精华套装',
  'admin', sysdate(), '', null
);

insert into shop_product values(
  103, '多功能料理机', 103, '家电', 40.00, 16.20, 22.50, 38.90, 100, '巨量千川', 'PDD123459', 
  'https://example.com/product/4', 'https://example.com/img/4.jpg', 
  899.00, 599.00, 5620, '0', '0', '厨房多功能料理机',
  'admin', sysdate(), '', null
);

insert into shop_product values(
  104, '男士运动休闲鞋', 104, '服饰', 36.50, 19.60, 31.20, 45.80, 100, '巨量千川', 'PDD123460', 
  'https://example.com/product/5', 'https://example.com/img/5.jpg', 
  399.00, 259.00, 15230, '0', '0', '舒适运动休闲鞋',
  'admin', sysdate(), '', null
);
