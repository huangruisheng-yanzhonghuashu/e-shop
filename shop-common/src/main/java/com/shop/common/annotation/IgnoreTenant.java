package com.shop.common.annotation;

import java.lang.annotation.*;

/**
 * 忽略租户隔离注解
 * 用于超级管理员查询或跨租户操作
 *
 * @author shop
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IgnoreTenant {

    /**
     * 忽略原因说明
     */
    String value() default "";
}
