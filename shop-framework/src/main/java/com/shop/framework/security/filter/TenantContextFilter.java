package com.shop.framework.security.filter;

import java.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.shop.common.core.domain.model.LoginUser;
import com.shop.common.utils.StringUtils;
import com.shop.common.utils.TenantContextHolder;
import com.shop.framework.web.service.TokenService;

/**
 * 租户上下文过滤器
 * 
 * @author shop
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 1)
public class TenantContextFilter extends OncePerRequestFilter
{
    @Autowired
    private TokenService tokenService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException
    {
        try
        {
            String tenantIdHeader = request.getHeader("X-Tenant-Id");
            if (StringUtils.isNotEmpty(tenantIdHeader))
            {
                TenantContextHolder.setTenantId(Long.valueOf(tenantIdHeader));
            }
            else
            {
                LoginUser loginUser = tokenService.getLoginUser(request);
                if (loginUser != null && loginUser.getTenantId() != null)
                {
                    TenantContextHolder.setTenantId(loginUser.getTenantId());
                }
            }

            chain.doFilter(request, response);
        }
        finally
        {
            TenantContextHolder.clear();
        }
    }
}
