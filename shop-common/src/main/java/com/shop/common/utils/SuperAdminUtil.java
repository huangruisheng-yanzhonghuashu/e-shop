package com.shop.common.utils;

import com.shop.common.core.tenant.TenantContextHolder;

/**
 * 超级管理员工具类
 *
 * @author shop
 */
public class SuperAdminUtil {

    /**
     * 超级管理员租户ID（0 表示超级管理员，可查看所有租户数据）
     */
    public static final Long SUPER_ADMIN_TENANT_ID = 0L;

    /**
     * 判断是否为超级管理员
     *
     * @return true 是超级管理员
     */
    public static boolean isSuperAdmin() {
        // 通过租户ID判断（0 表示超级管理员）
        Long tenantId = TenantContextHolder.getTenantId();
        return SUPER_ADMIN_TENANT_ID.equals(tenantId);
    }

    /**
     * 判断指定租户ID是否为超级管理员
     *
     * @param tenantId 租户ID
     * @return true 是超级管理员
     */
    public static boolean isSuperAdmin(Long tenantId) {
        return SUPER_ADMIN_TENANT_ID.equals(tenantId);
    }

    /**
     * 临时设置为超级管理员上下文（用于跨租户查询）
     * 注意：使用完后需要调用 clear() 清除上下文
     */
    public static void setSuperAdminContext() {
        TenantContextHolder.setTenantId(SUPER_ADMIN_TENANT_ID);
    }

    /**
     * 清除租户上下文
     */
    public static void clear() {
        TenantContextHolder.clear();
    }
}
