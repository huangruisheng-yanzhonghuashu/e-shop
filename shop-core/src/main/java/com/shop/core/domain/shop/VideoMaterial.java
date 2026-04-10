package com.shop.core.domain.shop;

import com.shop.common.annotation.Excel;
import com.shop.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 视频素材对象 video_material
 *
 * @author shop
 */
public class VideoMaterial extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 素材ID */
    private Long materialId;

    /** 素材名称 */
    @Excel(name = "素材名称")
    private String materialName;

    /** 素材类型（portrait人像 background背景 product产品展示 scene使用场景 copy文案） */
    @Excel(name = "素材类型", readConverterExp = "portrait=人像,background=背景,product=产品展示,scene=使用场景,copy=文案")
    private String materialType;

    /** 文件地址 */
    private String fileUrl;

    /** 缩略图地址 */
    private String thumbnail;

    /** 文件大小（字节） */
    @Excel(name = "文件大小")
    private Long fileSize;

    /** 时长（秒） */
    @Excel(name = "时长(秒)")
    private BigDecimal duration;

    /** 分辨率（如1920x1080） */
    @Excel(name = "分辨率")
    private String resolution;

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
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
                .append("materialId", getMaterialId())
                .append("materialName", getMaterialName())
                .append("materialType", getMaterialType())
                .append("fileUrl", getFileUrl())
                .append("thumbnail", getThumbnail())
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
