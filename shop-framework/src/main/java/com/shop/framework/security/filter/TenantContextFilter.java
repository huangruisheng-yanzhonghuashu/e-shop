package com.shop.framework.security.filter;

import com.shop.common.core.domain.model.LoginUser;
import com.shop.common.core.tenant.TenantContextHolder;
import com.shop.common.utils.StringUtils;
import com.shop.framework.web.service.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * 租户上下文过滤器
 * 从请求中提取租户ID并设置到上下文中
 *
 * @author shop
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 2) // 在 JwtAuthenticationTokenFilter 之后
public class TenantContextFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                     HttpServletResponse response,
                                     FilterChain chain) throws ServletException, IOException {
        try {
            // 1. 优先从请求头获取租户ID（用于开放平台等场景）
            String tenantIdHeader = request.getHeader("X-Tenant-Id");
            if (StringUtils.isNotEmpty(tenantIdHeader)) {
                TenantContextHolder.setTenantId(Long.valueOf(tenantIdHeader));
            } else {
                // 2. 从 Token 获取租户ID
                LoginUser loginUser = tokenService.getLoginUser(request);
                if (loginUser != null && loginUser.getTenantId() != null) {
                    TenantContextHolder.setTenantId(loginUser.getTenantId());
                }
            }

            chain.doFilter(request, response);
        } finally {
            // 请求结束后清除租户上下文
            TenantContextHolder.clear();
        }
    }
}
