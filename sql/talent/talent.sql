-- ----------------------------
-- 达人管理模块数据库脚本
-- ----------------------------

-- ----------------------------
-- 1. 达人信息表
-- ----------------------------
drop table if exists shop_talent;
create table shop_talent (
  talent_id         bigint(20)      not null auto_increment    comment '达人ID',
  talent_name       varchar(100)    not null                   comment '达人昵称',
  platform_type     varchar(20)     default ''                 comment '平台类型(douyin抖音/kuaishou快手/xiaohongshu小红书)',
  platform_account  varchar(100)    default ''                 comment '平台账号',
  account_name      varchar(100)    default ''                 comment '账号名称',
  fans_count        int(11)         default 0                  comment '粉丝数量',
  level             varchar(20)     default 'normal'           comment '达人等级(normal普通/vip优质/svip顶级)',
  commission_rate   decimal(5,2)    default 0.00               comment '默认佣金比例(%)',
  contact_name      varchar(50)     default ''                 comment '联系人姓名',
  contact_phone     varchar(20)     default ''                 comment '联系人电话',
  contact_wechat    varchar(50)     default ''                 comment '联系人微信',
  status            char(1)         default '0'                comment '状态（0正常 1停用）',
  del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default ''                 comment '备注',
  primary key (talent_id),
  key idx_platform_type (platform_type),
  key idx_status (status)
) engine=innodb auto_increment=100 comment = '达人信息表';

-- ----------------------------
-- 2. 达人选品关联表
-- ----------------------------
drop table if exists shop_talent_product;
create table shop_talent_product (
  id                bigint(20)      not null auto_increment    comment 'ID',
  talent_id         bigint(20)      not null                   comment '达人ID',
  product_id        bigint(20)      not null                   comment '商品ID',
  custom_price      decimal(10,2)   default null               comment '自定义售价',
  custom_commission decimal(5,2)    default null               comment '自定义佣金比例(%)',
  promote_status    char(1)         default '0'                comment '推广状态（0推广中 1已暂停 2已结束）',
  promote_start_time datetime                                 comment '推广开始时间',
  promote_end_time   datetime                                 comment '推广结束时间',
  sales_count       int(11)         default 0                  comment '销量',
  del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default ''                 comment '备注',
  primary key (id),
  unique key uk_talent_product (talent_id, product_id),
  key idx_talent_id (talent_id),
  key idx_product_id (product_id)
) engine=innodb auto_increment=100 comment = '达人选品关联表';

-- ----------------------------
-- 3. 达人订单表
-- ----------------------------
drop table if exists shop_talent_order;
create table shop_talent_order (
  order_id          bigint(20)      not null auto_increment    comment '订单ID',
  order_no          varchar(64)     not null                   comment '订单编号',
  talent_id         bigint(20)      not null                   comment '达人ID',
  talent_name       varchar(100)    default ''                 comment '达人名称',
  product_id        bigint(20)      not null                   comment '商品ID',
  product_name      varchar(200)    default ''                 comment '商品名称',
  platform_order_id varchar(100)    default ''                 comment '平台订单ID',
  order_amount      decimal(10,2)   default 0.00               comment '订单金额',
  commission_amount decimal(10,2)   default 0.00               comment '佣金金额',
  commission_rate   decimal(5,2)    default 0.00               comment '佣金比例',
  order_status      char(1)         default '0'                comment '订单状态（0待结算 1已结算 2已退款）',
  order_time        datetime                                   comment '下单时间',
  settle_time       datetime                                   comment '结算时间',
  del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default ''                 comment '备注',
  primary key (order_id),
  unique key uk_order_no (order_no),
  key idx_talent_id (talent_id),
  key idx_order_status (order_status),
  key idx_order_time (order_time)
) engine=innodb auto_increment=100 comment = '达人带货订单表';
