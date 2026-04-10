package com.shop.core.domain.shop;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shop.common.core.domain.BaseEntity;

/**
 * 收支明细对象 data_income_expense
 * 
 * @author shop
 */
public class DataIncomeExpense extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录ID */
    private Long recordId;

    /** 类型（1收入 2支出） */
    private String recordType;

    /** 分类（ad_spend广告投放 commission_commission佣金收入 refund退款 other其他） */
    private String category;

    /** 金额 */
    private BigDecimal amount;

    /** 关联ID（投放ID或订单ID） */
    private Long relatedId;

    /** 关联类型（delivery投放 order订单） */
    private String relatedType;

    /** 平台 */
    private String platform;

    /** 描述 */
    private String description;

    /** 发生日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date recordDate;

    /** 状态（0无效 1有效） */
    private String status;

    public Long getRecordId()
    {
        return recordId;
    }

    public void setRecordId(Long recordId)
    {
        this.recordId = recordId;
    }

    public String getRecordType()
    {
        return recordType;
    }

    public void setRecordType(String recordType)
    {
        this.recordType = recordType;
    }

    public String getCategory()
    {
        return category;
    }

    public void setCategory(String category)
    {
        this.category = category;
    }

    public BigDecimal getAmount()
    {
        return amount;
    }

    public void setAmount(BigDecimal amount)
    {
        this.amount = amount;
    }

    public Long getRelatedId()
    {
        return relatedId;
    }

    public void setRelatedId(Long relatedId)
    {
        this.relatedId = relatedId;
    }

    public String getRelatedType()
    {
        return relatedType;
    }

    public void setRelatedType(String relatedType)
    {
        this.relatedType = relatedType;
    }

    public String getPlatform()
    {
        return platform;
    }

    public void setPlatform(String platform)
    {
        this.platform = platform;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public Date getRecordDate()
    {
        return recordDate;
    }

    public void setRecordDate(Date recordDate)
    {
        this.recordDate = recordDate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    @Override
    public String toString() {
        return "DataIncomeExpense{" +
                "recordId=" + recordId +
                ", recordType='" + recordType + '\'' +
                ", category='" + category + '\'' +
                ", amount=" + amount +
                ", relatedId=" + relatedId +
                ", relatedType='" + relatedType + '\'' +
                ", platform='" + platform + '\'' +
                ", description='" + description + '\'' +
                ", recordDate=" + recordDate +
                ", status='" + status + '\'' +
                '}';
    }
}
