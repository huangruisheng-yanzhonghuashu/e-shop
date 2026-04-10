package com.shop.web.controller.shop;

import java.util.List;

import com.shop.core.domain.ShopProductPlatform;
import com.shop.core.service.IShopProductPlatformService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.shop.common.annotation.Log;
import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.enums.BusinessType;
import com.shop.common.core.page.TableDataInfo;

/**
 * 商品来源平台Controller
 * 
 * @author shop
 */
@RestController
@RequestMapping("/shop/product/platform")
public class ShopProductPlatformController extends BaseController
{
    @Autowired
    private IShopProductPlatformService platformService;

    /**
     * 查询商品来源平台列表
     */
    @PreAuthorize("@ss.hasPermi('shop:platform:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShopProductPlatform platform)
    {
        startPage();
        List<ShopProductPlatform> list = platformService.selectShopProductPlatformList(platform);
        return getDataTable(list);
    }

    /**
     * 获取商品来源平台详细信息
     */
    @PreAuthorize("@ss.hasPermi('shop:platform:query')")
    @GetMapping(value = "/{platformId}")
    public AjaxResult getInfo(@PathVariable("platformId") Long platformId)
    {
        return success(platformService.selectShopProductPlatformById(platformId));
    }

    /**
     * 新增商品来源平台
     */
    @PreAuthorize("@ss.hasPermi('shop:platform:add')")
    @Log(title = "商品来源平台", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShopProductPlatform platform)
    {
        return toAjax(platformService.insertShopProductPlatform(platform));
    }

    /**
     * 修改商品来源平台
     */
    @PreAuthorize("@ss.hasPermi('shop:platform:edit')")
    @Log(title = "商品来源平台", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShopProductPlatform platform)
    {
        return toAjax(platformService.updateShopProductPlatform(platform));
    }

    /**
     * 删除商品来源平台
     */
    @PreAuthorize("@ss.hasPermi('shop:platform:remove')")
    @Log(title = "商品来源平台", businessType = BusinessType.DELETE)
	@DeleteMapping("/{platformIds}")
    public AjaxResult remove(@PathVariable Long[] platformIds)
    {
        return toAjax(platformService.deleteShopProductPlatformByIds(platformIds));
    }
}
