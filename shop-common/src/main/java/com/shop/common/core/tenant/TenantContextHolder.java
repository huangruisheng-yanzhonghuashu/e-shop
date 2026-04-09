package com.shop.common.core.tenant;

import com.alibaba.ttl.TtlCallable;
import com.alibaba.ttl.TtlRunnable;
import com.alibaba.ttl.TransmittableThreadLocal;

import java.util.concurrent.Callable;

/**
 * 租户上下文持有者
 * 使用 TransmittableThreadLocal 支持线程池和异步场景
 *
 * @author shop
 */
public class TenantContextHolder {

    /**
     * 使用 TransmittableThreadLocal 替代 ThreadLocal
     * 支持：
     * 1. 线程池场景下的值传递
     * 2. 异步任务场景
     * 3. 父子线程值传递
     */
    private static final TransmittableThreadLocal<Long> TENANT_ID = new TransmittableThreadLocal<>();

    /**
     * 设置租户ID
     *
     * @param tenantId 租户ID
     */
    public static void setTenantId(Long tenantId) {
        TENANT_ID.set(tenantId);
    }

    /**
     * 获取租户ID
     *
     * @return 租户ID
     */
    public static Long getTenantId() {
        return TENANT_ID.get();
    }

    /**
     * 清除租户ID
     * 重要：必须在请求结束时调用，防止内存泄漏
     */
    public static void clear() {
        TENANT_ID.remove();
    }

    /**
     * 获取租户ID（带默认值）
     *
     * @param defaultValue 默认值
     * @return 租户ID，如果为空则返回默认值
     */
    public static Long getTenantId(Long defaultValue) {
        Long tenantId = TENANT_ID.get();
        return tenantId != null ? tenantId : defaultValue;
    }

    /**
     * 包装 Runnable，确保租户ID在线程池场景下传递
     * 使用 TTL 的 TtlRunnable 自动捕获和传递上下文
     *
     * @param runnable 原始 Runnable
     * @return 包装后的 Runnable
     */
    public static Runnable wrap(Runnable runnable) {
        if (runnable == null) {
            return null;
        }
        // TtlRunnable 会自动捕获当前线程的所有 TransmittableThreadLocal 值
        return TtlRunnable.get(runnable);
    }

    /**
     * 包装 Callable，确保租户ID在线程池场景下传递
     * 使用 TTL 的 TtlCallable 自动捕获和传递上下文
     *
     * @param callable 原始 Callable
     * @param <T>      返回类型
     * @return 包装后的 Callable
     */
    public static <T> Callable<T> wrap(Callable<T> callable) {
        if (callable == null) {
            return null;
        }
        // TtlCallable 会自动捕获当前线程的所有 TransmittableThreadLocal 值
        return TtlCallable.get(callable);
    }
}
