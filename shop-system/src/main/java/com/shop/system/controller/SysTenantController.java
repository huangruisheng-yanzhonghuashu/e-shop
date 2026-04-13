package com.shop.system.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.shop.common.annotation.Log;
import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.core.page.TableDataInfo;
import com.shop.common.enums.BusinessType;
import com.shop.common.utils.SuperAdminUtil;
import com.shop.common.utils.poi.ExcelUtil;
import com.shop.system.domain.SysTenant;
import com.shop.system.service.ISysTenantService;

/**
 * 租户管理 Controller
 * 
 * @author shop
 */
@RestController
@RequestMapping("/system/tenant")
public class SysTenantController extends BaseController
{
    @Autowired
    private ISysTenantService tenantService;

    /**
     * 获取租户列表
     */
    @PreAuthorize("@ss.hasPermi('system:tenant:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysTenant tenant)
    {
        // 只有超级管理员可以访问租户管理
        if (!SuperAdminUtil.isSuperAdmin())
        {
            return getDataTable(new ArrayList<>());
        }
        startPage();
        List<SysTenant> list = tenantService.selectTenantList(tenant);
        return getDataTable(list);
    }

    /**
     * 导出租户列表
     */
    @PreAuthorize("@ss.hasPermi('system:tenant:export')")
    @Log(title = "租户管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(SysTenant tenant)
    {
        if (!SuperAdminUtil.isSuperAdmin())
        {
            return AjaxResult.error("只有超级管理员可以导出租户数据");
        }
        List<SysTenant> list = tenantService.selectTenantList(tenant);
        ExcelUtil<SysTenant> util = new ExcelUtil<>(SysTenant.class);
        return util.exportExcel(list, "租户数据");
    }

    /**
     * 获取租户详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:tenant:query')")
    @GetMapping(value = "/{tenantId}")
    public AjaxResult getInfo(@PathVariable("tenantId") Long tenantId)
    {
        if (!SuperAdminUtil.isSuperAdmin())
        {
            return AjaxResult.error("只有超级管理员可以查看租户详情");
        }
        return AjaxResult.success(tenantService.selectTenantById(tenantId));
    }

    /**
     * 新增租户
     */
    @PreAuthorize("@ss.hasPermi('system:tenant:add')")
    @Log(title = "租户管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysTenant tenant)
    {
        if (!SuperAdminUtil.isSuperAdmin())
        {
            return AjaxResult.error("只有超级管理员可以添加租户");
        }
        if (!tenantService.checkTenantCodeUnique(tenant.getTenantCode()))
        {
            return AjaxResult.error("新增租户失败，租户编码已存在");
        }
        return toAjax(tenantService.insertTenant(tenant));
    }

    /**
     * 修改租户
     */
    @PreAuthorize("@ss.hasPermi('system:tenant:edit')")
    @Log(title = "租户管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysTenant tenant)
    {
        if (!SuperAdminUtil.isSuperAdmin())
        {
            return AjaxResult.error("只有超级管理员可以修改租户");
        }
        // 不能修改超级管理员租户
        if (tenant.getTenantId() != null && tenant.getTenantId() == 0L)
        {
            return AjaxResult.error("不能修改系统默认租户");
        }
        return toAjax(tenantService.updateTenant(tenant));
    }

    /**
     * 删除租户
     */
    @PreAuthorize("@ss.hasPermi('system:tenant:remove')")
    @Log(title = "租户管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{tenantIds}")
    public AjaxResult remove(@PathVariable Long[] tenantIds)
    {
        if (!SuperAdminUtil.isSuperAdmin())
        {
            return AjaxResult.error("只有超级管理员可以删除租户");
        }
        // 不能删除超级管理员租户
        for (Long tenantId : tenantIds)
        {
            if (tenantId != null && tenantId == 0L)
            {
                return AjaxResult.error("不能删除系统默认租户");
            }
        }
        return toAjax(tenantService.deleteTenantByIds(tenantIds));
    }

    /**
     * 获取所有租户（用于下拉选择）
     */
    @PreAuthorize("@ss.hasPermi('system:tenant:list')")
    @GetMapping("/all")
    public AjaxResult getAllTenant()
    {
        // 只有超级管理员可以获取所有租户列表
        if (!SuperAdminUtil.isSuperAdmin())
        {
            return AjaxResult.error("只有超级管理员可以查看所有租户");
        }
        List<SysTenant> list = tenantService.selectAllTenant();
        return AjaxResult.success(list);
    }
}
