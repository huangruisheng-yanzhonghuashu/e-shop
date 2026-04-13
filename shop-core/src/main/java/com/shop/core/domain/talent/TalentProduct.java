package com.shop.core.domain.talent;

import com.shop.common.annotation.Excel;
import com.shop.common.core.domain.BaseEntity;
import com.shop.core.domain.ShopProduct;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 达人选品关联对象 shop_talent_product
 *
 * @author shop
 * @date 2024-01-01
 */
public class TalentProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Long id;

    /**
     * 达人ID
     */
    @Excel(name = "达人ID")
    private Long talentId;

    /**
     * 商品ID
     */
    @Excel(name = "商品ID")
    private Long productId;

    /**
     * 自定义售价
     */
    @Excel(name = "自定义售价")
    private BigDecimal customPrice;

    /**
     * 自定义佣金比例(%)
     */
    @Excel(name = "自定义佣金比例", suffix = "%")
    private BigDecimal customCommission;

    /**
     * 推广状态（0推广中 1已暂停 2已结束）
     */
    @Excel(name = "推广状态")
    private String promoteStatus;

    /**
     * 推广开始时间
     */
    @Excel(name = "推广开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date promoteStartTime;

    /**
     * 推广结束时间
     */
    @Excel(name = "推广结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date promoteEndTime;

    /**
     * 销量
     */
    @Excel(name = "销量")
    private Integer salesCount;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    private String delFlag;

    /**
     * 达人信息（非数据库字段）
     */
    private Talent talent;

    /**
     * 商品信息（非数据库字段）
     */
    private ShopProduct product;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTalentId() {
        return talentId;
    }

    public void setTalentId(Long talentId) {
        this.talentId = talentId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public BigDecimal getCustomPrice() {
        return customPrice;
    }

    public void setCustomPrice(BigDecimal customPrice) {
        this.customPrice = customPrice;
    }

    public BigDecimal getCustomCommission() {
        return customCommission;
    }

    public void setCustomCommission(BigDecimal customCommission) {
        this.customCommission = customCommission;
    }

    public String getPromoteStatus() {
        return promoteStatus;
    }

    public void setPromoteStatus(String promoteStatus) {
        this.promoteStatus = promoteStatus;
    }

    public Date getPromoteStartTime() {
        return promoteStartTime;
    }

    public void setPromoteStartTime(Date promoteStartTime) {
        this.promoteStartTime = promoteStartTime;
    }

    public Date getPromoteEndTime() {
        return promoteEndTime;
    }

    public void setPromoteEndTime(Date promoteEndTime) {
        this.promoteEndTime = promoteEndTime;
    }

    public Integer getSalesCount() {
        return salesCount;
    }

    public void setSalesCount(Integer salesCount) {
        this.salesCount = salesCount;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public Talent getTalent() {
        return talent;
    }

    public void setTalent(Talent talent) {
        this.talent = talent;
    }

    public ShopProduct getProduct() {
        return product;
    }

    public void setProduct(ShopProduct product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("talentId", getTalentId())
                .append("productId", getProductId())
                .append("customPrice", getCustomPrice())
                .append("customCommission", getCustomCommission())
                .append("promoteStatus", getPromoteStatus())
                .append("promoteStartTime", getPromoteStartTime())
                .append("promoteEndTime", getPromoteEndTime())
                .append("salesCount", getSalesCount())
                .append("delFlag", getDelFlag())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
