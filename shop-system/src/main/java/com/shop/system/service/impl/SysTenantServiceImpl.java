package com.shop.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shop.common.annotation.IgnoreTenant;
import com.shop.system.domain.SysTenant;
import com.shop.system.mapper.SysTenantMapper;
import com.shop.system.service.ISysTenantService;

/**
 * 租户管理 Service实现
 * 
 * @author shop
 */
@Service
public class SysTenantServiceImpl implements ISysTenantService
{
    @Autowired
    private SysTenantMapper tenantMapper;

    /**
     * 查询租户列表 - 忽略租户拦截，超级管理员可查看所有租户
     */
    @Override
    @IgnoreTenant
    public List<SysTenant> selectTenantList(SysTenant tenant)
    {
        return tenantMapper.selectTenantList(tenant);
    }

    /**
     * 根据ID查询租户
     */
    @Override
    @IgnoreTenant
    public SysTenant selectTenantById(Long tenantId)
    {
        return tenantMapper.selectTenantById(tenantId);
    }

    /**
     * 校验租户编码是否唯一
     */
    @Override
    @IgnoreTenant
    public boolean checkTenantCodeUnique(String tenantCode)
    {
        SysTenant tenant = new SysTenant();
        tenant.setTenantCode(tenantCode);
        List<SysTenant> list = tenantMapper.selectTenantList(tenant);
        return list.isEmpty();
    }

    /**
     * 新增租户
     */
    @Override
    @IgnoreTenant
    public int insertTenant(SysTenant tenant)
    {
        tenant.setStatus("0"); // 默认正常状态
        return tenantMapper.insertTenant(tenant);
    }

    /**
     * 修改租户
     */
    @Override
    @IgnoreTenant
    public int updateTenant(SysTenant tenant)
    {
        return tenantMapper.updateTenant(tenant);
    }

    /**
     * 批量删除租户
     */
    @Override
    @IgnoreTenant
    public int deleteTenantByIds(Long[] tenantIds)
    {
        return tenantMapper.deleteTenantByIds(tenantIds);
    }

    /**
     * 查询所有租户
     */
    @Override
    @IgnoreTenant
    public List<SysTenant> selectAllTenant()
    {
        return tenantMapper.selectTenantList(new SysTenant());
    }
}
