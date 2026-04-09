-- ----------------------------
-- 视频素材中心相关表结构
-- ----------------------------

-- ----------------------------
-- 1、素材库表 video_material
-- ----------------------------
drop table if exists video_material;
create table video_material (
                                material_id   bigint(20)      not null auto_increment    comment '素材ID',
                                material_name varchar(100)   default '' comment '素材名称',
                                material_type varchar(50)    default '' comment '素材类型（portrait人像 background背景 product产品展示 scene使用场景 copy文案）',
                                file_url      varchar(500)   default '' comment '文件地址',
                                thumbnail     varchar(500)   default '' comment '缩略图地址',
                                file_size     bigint(20)      default 0                  comment '文件大小（字节）',
                                duration      decimal(10, 2) default 0.00 comment '时长（秒）',
                                resolution    varchar(50)    default '' comment '分辨率（如1920x1080）',
                                remark        varchar(500)   default null comment '备注',
                                create_by     varchar(64)    default '' comment '创建者',
                                create_time   datetime comment '创建时间',
                                update_by     varchar(64)    default '' comment '更新者',
                                update_time   datetime comment '更新时间',
                                primary key (material_id)
) engine=innodb auto_increment=1 comment='视频素材表';

-- ----------------------------
-- 2、模板管理表 video_template
-- ----------------------------
drop table if exists video_template;
create table video_template (
  template_id       bigint(20)      not null auto_increment    comment '模板ID',
  template_name     varchar(100)    default ''                 comment '模板名称',
  category          varchar(50)     default ''                 comment '模板分类（electronics电子产品 health健康护理 general通用 ai AI生成）',
  script            text                                       comment '文案脚本',
  remark            varchar(500)    default null               comment '备注',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  primary key (template_id)
) engine=innodb auto_increment=1 comment='视频模板表';

-- ----------------------------
-- 3、生成视频表 video_generated
-- ----------------------------
drop table if exists video_generated;
create table video_generated (
  video_id          bigint(20)      not null auto_increment    comment '视频ID',
  video_name        varchar(100)    default ''                 comment '视频名称',
  file_url          varchar(500)    default ''                 comment '文件地址',
  status            char(1)         default '0'                comment '状态（0生成中 1已完成）',
  template_id       bigint(20)      default null               comment '关联模板ID',
  material_ids      varchar(500)    default ''                 comment '关联素材ID集合',
  file_size         bigint(20)      default 0                  comment '文件大小（字节）',
  duration          decimal(10,2)   default 0.00               comment '时长（秒）',
  resolution        varchar(50)     default ''                 comment '分辨率',
  remark            varchar(500)    default null               comment '备注',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  primary key (video_id)
) engine=innodb auto_increment=1 comment='生成视频表';
