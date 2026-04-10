package com.shop.web.controller.talent;

import com.shop.common.annotation.Log;
import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.core.page.TableDataInfo;
import com.shop.common.enums.BusinessType;
import com.shop.core.domain.talent.TalentProduct;
import com.shop.core.service.ITalentProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 达人选品关联Controller
 *
 * @author shop
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/talent/product")
public class TalentProductController extends BaseController {

    @Autowired
    private ITalentProductService talentProductService;

    /**
     * 查询达人选品关联列表
     */
    @PreAuthorize("@ss.hasPermi('talent:product:query')")
    @GetMapping("/list")
    public TableDataInfo list(TalentProduct talentProduct) {
        startPage();
        List<TalentProduct> list = talentProductService.selectTalentProductList(talentProduct);
        return getDataTable(list);
    }

    /**
     * 获取达人选品关联详细信息
     */
    @PreAuthorize("@ss.hasPermi('talent:product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return AjaxResult.success(talentProductService.selectTalentProductById(id));
    }

    /**
     * 新增达人选品关联
     */
    @PreAuthorize("@ss.hasPermi('talent:product:add')")
    @Log(title = "达人选品关联", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TalentProduct talentProduct) {
        String result = talentProductService.checkTalentProductUnique(talentProduct);
        if (!"0".equals(result)) {
            return AjaxResult.error(result);
        }
        return toAjax(talentProductService.insertTalentProduct(talentProduct));
    }

    /**
     * 修改达人选品关联
     */
    @PreAuthorize("@ss.hasPermi('talent:product:edit')")
    @Log(title = "达人选品关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TalentProduct talentProduct) {
        return toAjax(talentProductService.updateTalentProduct(talentProduct));
    }

    /**
     * 删除达人选品关联
     */
    @PreAuthorize("@ss.hasPermi('talent:product:remove')")
    @Log(title = "达人选品关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(talentProductService.deleteTalentProductByIds(ids));
    }
}
