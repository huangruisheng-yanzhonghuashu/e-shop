package com.shop.system.mapper;

import com.shop.system.domain.SysTenant;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 租户信息Mapper接口
 *
 * @author shop
 */
public interface SysTenantMapper {

    /**
     * 查询租户信息
     *
     * @param tenantId 租户ID
     * @return 租户信息
     */
    SysTenant selectTenantById(Long tenantId);

    /**
     * 根据租户编码查询租户
     *
     * @param tenantCode 租户编码
     * @return 租户信息
     */
    SysTenant selectTenantByCode(@Param("tenantCode") String tenantCode);

    /**
     * 查询租户列表
     *
     * @param tenant 租户信息
     * @return 租户集合
     */
    List<SysTenant> selectTenantList(SysTenant tenant);

    /**
     * 新增租户
     *
     * @param tenant 租户信息
     * @return 结果
     */
    int insertTenant(SysTenant tenant);

    /**
     * 修改租户
     *
     * @param tenant 租户信息
     * @return 结果
     */
    int updateTenant(SysTenant tenant);

    /**
     * 删除租户
     *
     * @param tenantId 租户ID
     * @return 结果
     */
    int deleteTenantById(Long tenantId);

    /**
     * 批量删除租户
     *
     * @param tenantIds 需要删除的数据ID
     * @return 结果
     */
    int deleteTenantByIds(Long[] tenantIds);
}
