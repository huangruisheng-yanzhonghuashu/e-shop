package com.shop.core.domain.shop;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 投放数据每日统计对象 data_ad_daily_stats
 * 
 * @author shop
 */
public class DataAdDailyStats
{
    private static final long serialVersionUID = 1L;

    /** 统计ID */
    private Long statsId;

    /** 投放记录ID */
    private Long deliveryId;

    /** 统计日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date statDate;

    /** 投放平台 */
    private String platform;

    /** 当日消耗金额 */
    private BigDecimal spendAmount;

    /** 曝光量 */
    private Long impressions;

    /** 点击量 */
    private Long clicks;

    /** 点击率(%) */
    private BigDecimal ctr;

    /** 视频播放量 */
    private Long videoViews;

    /** 视频完播量 */
    private Long videoCompletes;

    /** 完播率(%) */
    private BigDecimal completionRate;

    /** 订单数量 */
    private Integer ordersCount;

    /** 订单金额 */
    private BigDecimal ordersAmount;

    /** 佣金收入 */
    private BigDecimal commissionAmount;

    /** 投资回报率(%) */
    private BigDecimal roi;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    public Long getStatsId()
    {
        return statsId;
    }

    public void setStatsId(Long statsId)
    {
        this.statsId = statsId;
    }

    public Long getDeliveryId()
    {
        return deliveryId;
    }

    public void setDeliveryId(Long deliveryId)
    {
        this.deliveryId = deliveryId;
    }

    public Date getStatDate()
    {
        return statDate;
    }

    public void setStatDate(Date statDate)
    {
        this.statDate = statDate;
    }

    public String getPlatform()
    {
        return platform;
    }

    public void setPlatform(String platform)
    {
        this.platform = platform;
    }

    public BigDecimal getSpendAmount()
    {
        return spendAmount;
    }

    public void setSpendAmount(BigDecimal spendAmount)
    {
        this.spendAmount = spendAmount;
    }

    public Long getImpressions()
    {
        return impressions;
    }

    public void setImpressions(Long impressions)
    {
        this.impressions = impressions;
    }

    public Long getClicks()
    {
        return clicks;
    }

    public void setClicks(Long clicks)
    {
        this.clicks = clicks;
    }

    public BigDecimal getCtr()
    {
        return ctr;
    }

    public void setCtr(BigDecimal ctr)
    {
        this.ctr = ctr;
    }

    public Long getVideoViews()
    {
        return videoViews;
    }

    public void setVideoViews(Long videoViews)
    {
        this.videoViews = videoViews;
    }

    public Long getVideoCompletes()
    {
        return videoCompletes;
    }

    public void setVideoCompletes(Long videoCompletes)
    {
        this.videoCompletes = videoCompletes;
    }

    public BigDecimal getCompletionRate()
    {
        return completionRate;
    }

    public void setCompletionRate(BigDecimal completionRate)
    {
        this.completionRate = completionRate;
    }

    public Integer getOrdersCount()
    {
        return ordersCount;
    }

    public void setOrdersCount(Integer ordersCount)
    {
        this.ordersCount = ordersCount;
    }

    public BigDecimal getOrdersAmount()
    {
        return ordersAmount;
    }

    public void setOrdersAmount(BigDecimal ordersAmount)
    {
        this.ordersAmount = ordersAmount;
    }

    public BigDecimal getCommissionAmount()
    {
        return commissionAmount;
    }

    public void setCommissionAmount(BigDecimal commissionAmount)
    {
        this.commissionAmount = commissionAmount;
    }

    public BigDecimal getRoi()
    {
        return roi;
    }

    public void setRoi(BigDecimal roi)
    {
        this.roi = roi;
    }

    public Date getCreateTime()
    {
        return createTime;
    }

    public void setCreateTime(Date createTime)
    {
        this.createTime = createTime;
    }

    public Date getUpdateTime()
    {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime)
    {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "DataAdDailyStats{" +
                "statsId=" + statsId +
                ", deliveryId=" + deliveryId +
                ", statDate=" + statDate +
                ", platform='" + platform + '\'' +
                ", spendAmount=" + spendAmount +
                ", impressions=" + impressions +
                ", clicks=" + clicks +
                ", ctr=" + ctr +
                ", videoViews=" + videoViews +
                ", videoCompletes=" + videoCompletes +
                ", completionRate=" + completionRate +
                ", ordersCount=" + ordersCount +
                ", ordersAmount=" + ordersAmount +
                ", commissionAmount=" + commissionAmount +
                ", roi=" + roi +
                '}';
    }
}
