package com.shop.core.domain;

import java.math.BigDecimal;
import com.shop.common.annotation.Excel;
import com.shop.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 选品信息对象 shop_product
 * 
 * @author shop
 */
public class ShopProduct extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 商品ID */
    private Long productId;

    /** 商品名称 */
    @Excel(name = "商品名称")
    private String productName;

    /** 商品分类ID */
    private Long categoryId;

    /** 商品分类名称（冗余） */
    @Excel(name = "分类")
    private String categoryName;

    /** 佣金比例(%) */
    @Excel(name = "佣金比例")
    private BigDecimal commissionRate;

    /** 近3天涨幅(%) */
    @Excel(name = "近3天涨幅")
    private BigDecimal increaseRate3d;

    /** 近7天涨幅(%) */
    @Excel(name = "近7天涨幅")
    private BigDecimal increaseRate7d;

    /** 近15天涨幅(%) */
    @Excel(name = "近15天涨幅")
    private BigDecimal increaseRate15d;

    /** 来源平台ID */
    private Long platformId;

    /** 来源平台名称（冗余） */
    @Excel(name = "来源平台")
    private String platformName;

    /** 平台商品ID */
    private String platformProductId;

    /** 商品链接 */
    private String productUrl;

    /** 商品主图URL */
    private String imageUrl;

    /** 原价 */
    @Excel(name = "原价")
    private BigDecimal originalPrice;

    /** 现价 */
    @Excel(name = "现价")
    private BigDecimal currentPrice;

    /** 销量 */
    @Excel(name = "销量")
    private Integer salesCount;

    /** 状态（0活跃 1停用） */
    @Excel(name = "状态", readConverterExp = "0=活跃,1=停用")
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public Long getProductId()
    {
        return productId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    public String getCategoryName()
    {
        return categoryName;
    }

    public void setCategoryName(String categoryName)
    {
        this.categoryName = categoryName;
    }

    public BigDecimal getCommissionRate()
    {
        return commissionRate;
    }

    public void setCommissionRate(BigDecimal commissionRate)
    {
        this.commissionRate = commissionRate;
    }

    public BigDecimal getIncreaseRate3d()
    {
        return increaseRate3d;
    }

    public void setIncreaseRate3d(BigDecimal increaseRate3d)
    {
        this.increaseRate3d = increaseRate3d;
    }

    public BigDecimal getIncreaseRate7d()
    {
        return increaseRate7d;
    }

    public void setIncreaseRate7d(BigDecimal increaseRate7d)
    {
        this.increaseRate7d = increaseRate7d;
    }

    public BigDecimal getIncreaseRate15d()
    {
        return increaseRate15d;
    }

    public void setIncreaseRate15d(BigDecimal increaseRate15d)
    {
        this.increaseRate15d = increaseRate15d;
    }

    public Long getPlatformId()
    {
        return platformId;
    }

    public void setPlatformId(Long platformId)
    {
        this.platformId = platformId;
    }

    public String getPlatformName()
    {
        return platformName;
    }

    public void setPlatformName(String platformName)
    {
        this.platformName = platformName;
    }

    public String getPlatformProductId()
    {
        return platformProductId;
    }

    public void setPlatformProductId(String platformProductId)
    {
        this.platformProductId = platformProductId;
    }

    public String getProductUrl()
    {
        return productUrl;
    }

    public void setProductUrl(String productUrl)
    {
        this.productUrl = productUrl;
    }

    public String getImageUrl()
    {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl)
    {
        this.imageUrl = imageUrl;
    }

    public BigDecimal getOriginalPrice()
    {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice)
    {
        this.originalPrice = originalPrice;
    }

    public BigDecimal getCurrentPrice()
    {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice)
    {
        this.currentPrice = currentPrice;
    }

    public Integer getSalesCount()
    {
        return salesCount;
    }

    public void setSalesCount(Integer salesCount)
    {
        this.salesCount = salesCount;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("categoryId", getCategoryId())
            .append("categoryName", getCategoryName())
            .append("commissionRate", getCommissionRate())
            .append("increaseRate3d", getIncreaseRate3d())
            .append("increaseRate7d", getIncreaseRate7d())
            .append("increaseRate15d", getIncreaseRate15d())
            .append("platformId", getPlatformId())
            .append("platformName", getPlatformName())
            .append("platformProductId", getPlatformProductId())
            .append("productUrl", getProductUrl())
            .append("imageUrl", getImageUrl())
            .append("originalPrice", getOriginalPrice())
            .append("currentPrice", getCurrentPrice())
            .append("salesCount", getSalesCount())
            .append("status", getStatus())
            .append("delFlag", getDelFlag())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
