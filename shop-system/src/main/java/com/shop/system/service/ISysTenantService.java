package com.shop.system.service;

import java.util.List;
import com.shop.system.domain.SysTenant;

/**
 * 租户管理 Service接口
 * 
 * @author shop
 */
public interface ISysTenantService
{
    /**
     * 查询租户列表
     * 
     * @param tenant 租户查询条件
     * @return 租户列表
     */
    public List<SysTenant> selectTenantList(SysTenant tenant);

    /**
     * 根据ID查询租户
     * 
     * @param tenantId 租户ID
     * @return 租户信息
     */
    public SysTenant selectTenantById(Long tenantId);

    /**
     * 校验租户编码是否唯一
     * 
     * @param tenantCode 租户编码
     * @return 结果
     */
    public boolean checkTenantCodeUnique(String tenantCode);

    /**
     * 新增租户
     * 
     * @param tenant 租户信息
     * @return 结果
     */
    public int insertTenant(SysTenant tenant);

    /**
     * 修改租户
     * 
     * @param tenant 租户信息
     * @return 结果
     */
    public int updateTenant(SysTenant tenant);

    /**
     * 批量删除租户
     * 
     * @param tenantIds 租户ID数组
     * @return 结果
     */
    public int deleteTenantByIds(Long[] tenantIds);

    /**
     * 查询所有租户
     * 
     * @return 租户列表
     */
    public List<SysTenant> selectAllTenant();
}
