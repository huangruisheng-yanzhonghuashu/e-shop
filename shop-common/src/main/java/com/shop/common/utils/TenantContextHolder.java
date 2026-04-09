package com.shop.common.utils;

/**
 * 租户上下文持有者
 * 
 * @author shop
 */
public class TenantContextHolder
{
    private static final ThreadLocal<Long> TENANT_ID = new ThreadLocal<>();

    /**
     * 设置租户ID
     */
    public static void setTenantId(Long tenantId)
    {
        TENANT_ID.set(tenantId);
    }

    /**
     * 获取租户ID
     */
    public static Long getTenantId()
    {
        return TENANT_ID.get();
    }

    /**
     * 清除租户ID
     */
    public static void clear()
    {
        TENANT_ID.remove();
    }
}
