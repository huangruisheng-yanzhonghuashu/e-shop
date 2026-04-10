package com.shop.core.domain.shop;

import com.shop.common.annotation.Excel;
import com.shop.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 生成视频对象 video_generated
 *
 * @author shop
 */
public class VideoGenerated extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 视频ID */
    private Long videoId;

    /** 视频名称 */
    @Excel(name = "视频名称")
    private String videoName;

    /** 文件地址 */
    private String fileUrl;

    /** 状态（0生成中 1已完成） */
    @Excel(name = "状态", readConverterExp = "0=生成中,1=已完成")
    private String status;

    /** 关联模板ID */
    private Long templateId;

    /** 关联素材ID集合 */
    private String materialIds;

    /** 文件大小（字节） */
    @Excel(name = "文件大小")
    private Long fileSize;

    /** 时长（秒） */
    @Excel(name = "时长(秒)")
    private BigDecimal duration;

    /** 分辨率 */
    @Excel(name = "分辨率")
    private String resolution;

    public Long getVideoId() {
        return videoId;
    }

    public void setVideoId(Long videoId) {
        this.videoId = videoId;
    }

    public String getVideoName() {
        return videoName;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getTemplateId() {
        return templateId;
    }

    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    public String getMaterialIds() {
        return materialIds;
    }

    public void setMaterialIds(String materialIds) {
        this.materialIds = materialIds;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public BigDecimal getDuration() {
        return duration;
    }

    public void setDuration(BigDecimal duration) {
        this.duration = duration;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("videoId", getVideoId())
                .append("videoName", getVideoName())
                .append("fileUrl", getFileUrl())
                .append("status", getStatus())
                .append("templateId", getTemplateId())
                .append("materialIds", getMaterialIds())
                .append("fileSize", getFileSize())
                .append("duration", getDuration())
                .append("resolution", getResolution())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
