package com.shop.web.controller.shop;

import java.util.List;

import com.shop.core.domain.ShopProduct;
import com.shop.core.service.IShopProductService;
import jakarta.servlet.http.HttpServletResponse;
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
import com.shop.common.utils.poi.ExcelUtil;
import com.shop.common.core.page.TableDataInfo;

/**
 * 选品信息Controller
 * 
 * @author shop
 */
@RestController
@RequestMapping("/shop/product")
public class ShopProductController extends BaseController
{
    @Autowired
    private IShopProductService shopProductService;

    /**
     * 查询选品信息列表
     */
    @PreAuthorize("@ss.hasPermi('shop:product:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShopProduct shopProduct)
    {
        startPage();
        List<ShopProduct> list = shopProductService.selectShopProductList(shopProduct);
        return getDataTable(list);
    }

    /**
     * 导出选品信息列表
     */
    @PreAuthorize("@ss.hasPermi('shop:product:export')")
    @Log(title = "选品信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShopProduct shopProduct)
    {
        List<ShopProduct> list = shopProductService.selectShopProductList(shopProduct);
        ExcelUtil<ShopProduct> util = new ExcelUtil<ShopProduct>(ShopProduct.class);
        util.exportExcel(response, list, "选品信息数据");
    }

    /**
     * 获取选品信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('shop:product:query')")
    @GetMapping(value = "/{productId}")
    public AjaxResult getInfo(@PathVariable("productId") Long productId)
    {
        return success(shopProductService.selectShopProductById(productId));
    }

    /**
     * 新增选品信息
     */
    @PreAuthorize("@ss.hasPermi('shop:product:add')")
    @Log(title = "选品信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShopProduct shopProduct)
    {
        return toAjax(shopProductService.insertShopProduct(shopProduct));
    }

    /**
     * 修改选品信息
     */
    @PreAuthorize("@ss.hasPermi('shop:product:edit')")
    @Log(title = "选品信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShopProduct shopProduct)
    {
        return toAjax(shopProductService.updateShopProduct(shopProduct));
    }

    /**
     * 删除选品信息
     */
    @PreAuthorize("@ss.hasPermi('shop:product:remove')")
    @Log(title = "选品信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{productIds}")
    public AjaxResult remove(@PathVariable Long[] productIds)
    {
        return toAjax(shopProductService.deleteShopProductByIds(productIds));
    }
}
