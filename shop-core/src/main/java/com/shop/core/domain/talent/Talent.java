package com.shop.core.domain.talent;

import com.shop.common.annotation.Excel;
import com.shop.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 达人信息对象 shop_talent
 *
 * @author shop
 * @date 2024-01-01
 */
public class Talent extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 达人ID
     */
    private Long talentId;

    /**
     * 达人昵称
     */
    @Excel(name = "达人昵称")
    private String talentName;

    /**
     * 平台类型(douyin抖音/kuaishou快手/xiaohongshu小红书)
     */
    @Excel(name = "平台类型")
    private String platformType;

    /**
     * 平台账号
     */
    @Excel(name = "平台账号")
    private String platformAccount;

    /**
     * 账号名称
     */
    @Excel(name = "账号名称")
    private String accountName;

    /**
     * 粉丝数量
     */
    @Excel(name = "粉丝数量")
    private Integer fansCount;

    /**
     * 达人等级(normal普通/vip优质/svip顶级)
     */
    @Excel(name = "达人等级")
    private String level;

    /**
     * 默认佣金比例(%)
     */
    @Excel(name = "默认佣金比例", suffix = "%")
    private BigDecimal commissionRate;

    /**
     * 联系人姓名
     */
    @Excel(name = "联系人姓名")
    private String contactName;

    /**
     * 联系人电话
     */
    @Excel(name = "联系人电话")
    private String contactPhone;

    /**
     * 联系人微信
     */
    @Excel(name = "联系人微信")
    private String contactWechat;

    /**
     * 状态（0正常 1停用）
     */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    private String delFlag;

    public Long getTalentId() {
        return talentId;
    }

    public void setTalentId(Long talentId) {
        this.talentId = talentId;
    }

    public String getTalentName() {
        return talentName;
    }

    public void setTalentName(String talentName) {
        this.talentName = talentName;
    }

    public String getPlatformType() {
        return platformType;
    }

    public void setPlatformType(String platformType) {
        this.platformType = platformType;
    }

    public String getPlatformAccount() {
        return platformAccount;
    }

    public void setPlatformAccount(String platformAccount) {
        this.platformAccount = platformAccount;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public Integer getFansCount() {
        return fansCount;
    }

    public void setFansCount(Integer fansCount) {
        this.fansCount = fansCount;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public BigDecimal getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(BigDecimal commissionRate) {
        this.commissionRate = commissionRate;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getContactWechat() {
        return contactWechat;
    }

    public void setContactWechat(String contactWechat) {
        this.contactWechat = contactWechat;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("talentId", getTalentId())
                .append("talentName", getTalentName())
                .append("platformType", getPlatformType())
                .append("platformAccount", getPlatformAccount())
                .append("accountName", getAccountName())
                .append("fansCount", getFansCount())
                .append("level", getLevel())
                .append("commissionRate", getCommissionRate())
                .append("contactName", getContactName())
                .append("contactPhone", getContactPhone())
                .append("contactWechat", getContactWechat())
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
