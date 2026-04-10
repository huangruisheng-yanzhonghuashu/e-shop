package com.shop.core.domain.shop;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shop.common.core.domain.BaseEntity;

/**
 * 广告投放记录对象 data_ad_delivery
 * 
 * @author shop
 */
public class DataAdDelivery extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 投放记录ID */
    private Long deliveryId;

    /** 广告名称 */
    private String adName;

    /** 投放平台（douyin抖音 kuaishou快手 xiaohongshu小红书） */
    private String platform;

    /** 广告类型（video视频广告 image图片广告 live直播） */
    private String adType;

    /** 投放金额 */
    private BigDecimal spendAmount;

    /** 开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    /** 结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    /** 状态（0已停止 1投放中 2已完成） */
    private String status;

    /** 关联视频ID */
    private Long videoId;

    /** 关联商品ID */
    private Long productId;

    /** 目标受众描述 */
    private String targetAudience;

    public Long getDeliveryId()
    {
        return deliveryId;
    }

    public void setDeliveryId(Long deliveryId)
    {
        this.deliveryId = deliveryId;
    }

    public String getAdName()
    {
        return adName;
    }

    public void setAdName(String adName)
    {
        this.adName = adName;
    }

    public String getPlatform()
    {
        return platform;
    }

    public void setPlatform(String platform)
    {
        this.platform = platform;
    }

    public String getAdType()
    {
        return adType;
    }

    public void setAdType(String adType)
    {
        this.adType = adType;
    }

    public BigDecimal getSpendAmount()
    {
        return spendAmount;
    }

    public void setSpendAmount(BigDecimal spendAmount)
    {
        this.spendAmount = spendAmount;
    }

    public Date getStartDate()
    {
        return startDate;
    }

    public void setStartDate(Date startDate)
    {
        this.startDate = startDate;
    }

    public Date getEndDate()
    {
        return endDate;
    }

    public void setEndDate(Date endDate)
    {
        this.endDate = endDate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Long getVideoId()
    {
        return videoId;
    }

    public void setVideoId(Long videoId)
    {
        this.videoId = videoId;
    }

    public Long getProductId()
    {
        return productId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public String getTargetAudience()
    {
        return targetAudience;
    }

    public void setTargetAudience(String targetAudience)
    {
        this.targetAudience = targetAudience;
    }

    @Override
    public String toString() {
        return "DataAdDelivery{" +
                "deliveryId=" + deliveryId +
                ", adName='" + adName + '\'' +
                ", platform='" + platform + '\'' +
                ", adType='" + adType + '\'' +
                ", spendAmount=" + spendAmount +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", status='" + status + '\'' +
                ", videoId=" + videoId +
                ", productId=" + productId +
                ", targetAudience='" + targetAudience + '\'' +
                '}';
    }
}
