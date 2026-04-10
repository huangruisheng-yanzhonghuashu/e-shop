-- ----------------------------
-- 数据中心相关表结构
-- 与视频素材中心表独立
-- ----------------------------

-- ----------------------------
-- 1、投放记录表 data_ad_delivery
-- 记录每次广告投放的数据
-- ----------------------------
drop table if exists data_ad_delivery;
create table data_ad_delivery (
  delivery_id       bigint(20)      not null auto_increment    comment '投放记录ID',
  ad_name           varchar(200)    default ''                 comment '广告名称',
  platform          varchar(50)     default ''                 comment '投放平台（douyin抖音 kuaishou快手 xiaohongshu小红书）',
  ad_type           varchar(50)     default ''                 comment '广告类型（video视频广告 image图片广告 live直播）',
  spend_amount      decimal(12, 2)  default 0.00               comment '投放金额',
  start_date        date                                       comment '开始日期',
  end_date          date                                       comment '结束日期',
  status            char(1)         default '1'                comment '状态（0已停止 1投放中 2已完成）',
  video_id          bigint(20)      default null               comment '关联视频ID',
  product_id        bigint(20)      default null               comment '关联商品ID',
  target_audience   varchar(500)    default ''                 comment '目标受众描述',
  remark            varchar(500)    default null               comment '备注',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  primary key (delivery_id),
  index idx_platform (platform),
  index idx_status (status),
  index idx_date (start_date, end_date)
) engine=innodb auto_increment=1 comment='广告投放记录表';

-- ----------------------------
-- 2、投放数据每日统计表 data_ad_daily_stats
-- 记录每天投放的详细数据统计
-- ----------------------------
drop table if exists data_ad_daily_stats;
create table data_ad_daily_stats (
  stats_id          bigint(20)      not null auto_increment    comment '统计ID',
  delivery_id       bigint(20)      not null                   comment '投放记录ID',
  stat_date         date                                       comment '统计日期',
  platform          varchar(50)     default ''                 comment '投放平台',
  spend_amount      decimal(12, 2)  default 0.00               comment '当日消耗金额',
  impressions       bigint(20)      default 0                  comment '曝光量',
  clicks            bigint(20)      default 0                  comment '点击量',
  ctr               decimal(5, 2)   default 0.00               comment '点击率(%)',
  video_views       bigint(20)      default 0                  comment '视频播放量',
  video_completes   bigint(20)      default 0                  comment '视频完播量',
  completion_rate   decimal(5, 2)   default 0.00               comment '完播率(%)',
  orders_count      int(11)         default 0                  comment '订单数量',
  orders_amount     decimal(12, 2)  default 0.00               comment '订单金额',
  commission_amount decimal(12, 2)  default 0.00               comment '佣金收入',
  roi               decimal(5, 2)   default 0.00               comment '投资回报率(%)',
  create_time       datetime                                   comment '创建时间',
  update_time       datetime                                   comment '更新时间',
  primary key (stats_id),
  unique key uk_delivery_date (delivery_id, stat_date),
  index idx_stat_date (stat_date),
  index idx_platform (platform)
) engine=innodb auto_increment=1 comment='投放数据每日统计表';

-- ----------------------------
-- 3、投放订单表 data_ad_order
-- 记录通过广告投放带来的订单
-- ----------------------------
drop table if exists data_ad_order;
create table data_ad_order (
  order_id          bigint(20)      not null auto_increment    comment '订单ID',
  delivery_id       bigint(20)      not null                   comment '投放记录ID',
  platform          varchar(50)     default ''                 comment '来源平台',
  order_no          varchar(100)    default ''                 comment '订单编号',
  product_id        bigint(20)      default null               comment '商品ID',
  product_name      varchar(200)    default ''                 comment '商品名称',
  order_amount      decimal(12, 2)  default 0.00               comment '订单金额',
  commission_rate   decimal(5, 2)   default 0.00               comment '佣金比例(%)',
  commission_amount decimal(12, 2)  default 0.00               comment '佣金金额',
  buyer_id          varchar(100)    default ''                 comment '买家ID',
  order_status      char(1)         default '0'                comment '订单状态（0待支付 1已支付 2已发货 3已完成 4已退款）',
  order_time        datetime                                   comment '下单时间',
  pay_time          datetime                                   comment '支付时间',
  remark            varchar(500)    default null               comment '备注',
  create_time       datetime                                   comment '创建时间',
  update_time       datetime                                   comment '更新时间',
  primary key (order_id),
  index idx_delivery_id (delivery_id),
  index idx_platform (platform),
  index idx_order_time (order_time),
  index idx_order_status (order_status)
) engine=innodb auto_increment=1 comment='投放订单表';

-- ----------------------------
-- 4、收支明细表 data_income_expense
-- 记录收入和支出明细
-- ----------------------------
drop table if exists data_income_expense;
create table data_income_expense (
  record_id         bigint(20)      not null auto_increment    comment '记录ID',
  record_type       char(1)         not null                   comment '类型（1收入 2支出）',
  category          varchar(50)     default ''                 comment '分类（ad_spend广告投放 commission_commission佣金收入 refund退款 other其他）',
  amount            decimal(12, 2)  default 0.00               comment '金额',
  related_id        bigint(20)      default null               comment '关联ID（投放ID或订单ID）',
  related_type      varchar(50)     default ''                 comment '关联类型（delivery投放 order订单）',
  platform          varchar(50)     default ''                 comment '平台',
  description       varchar(500)    default ''                 comment '描述',
  record_date       date                                       comment '发生日期',
  status            char(1)         default '1'                comment '状态（0无效 1有效）',
  remark            varchar(500)    default null               comment '备注',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  primary key (record_id),
  index idx_record_type (record_type),
  index idx_category (category),
  index idx_record_date (record_date),
  index idx_related (related_id, related_type)
) engine=innodb auto_increment=1 comment='收支明细表';
