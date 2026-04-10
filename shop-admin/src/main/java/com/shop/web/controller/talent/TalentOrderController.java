package com.shop.web.controller.talent;

import com.shop.common.annotation.Log;
import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.core.page.TableDataInfo;
import com.shop.common.enums.BusinessType;
import com.shop.common.utils.poi.ExcelUtil;
import com.shop.core.domain.talent.TalentOrder;
import com.shop.core.service.ITalentOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 达人带货订单Controller
 *
 * @author shop
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/talent/order")
public class TalentOrderController extends BaseController {

    @Autowired
    private ITalentOrderService talentOrderService;

    /**
     * 查询达人带货订单列表
     */
    @PreAuthorize("@ss.hasPermi('talent:order:query')")
    @GetMapping("/list")
    public TableDataInfo list(TalentOrder talentOrder) {
        startPage();
        List<TalentOrder> list = talentOrderService.selectTalentOrderList(talentOrder);
        return getDataTable(list);
    }

    /**
     * 导出达人带货订单列表
     */
    @PreAuthorize("@ss.hasPermi('talent:order:export')")
    @Log(title = "达人带货订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TalentOrder talentOrder) {
        List<TalentOrder> list = talentOrderService.selectTalentOrderList(talentOrder);
        ExcelUtil<TalentOrder> util = new ExcelUtil<TalentOrder>(TalentOrder.class);
        util.exportExcel(response, list, "达人带货订单数据");
    }

    /**
     * 获取达人带货订单详细信息
     */
    @PreAuthorize("@ss.hasPermi('talent:order:query')")
    @GetMapping(value = "/{orderId}")
    public AjaxResult getInfo(@PathVariable("orderId") Long orderId) {
        return AjaxResult.success(talentOrderService.selectTalentOrderByOrderId(orderId));
    }

    /**
     * 新增达人带货订单
     */
    @PreAuthorize("@ss.hasPermi('talent:order:add')")
    @Log(title = "达人带货订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TalentOrder talentOrder) {
        return toAjax(talentOrderService.insertTalentOrder(talentOrder));
    }

    /**
     * 修改达人带货订单
     */
    @PreAuthorize("@ss.hasPermi('talent:order:edit')")
    @Log(title = "达人带货订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TalentOrder talentOrder) {
        return toAjax(talentOrderService.updateTalentOrder(talentOrder));
    }

    /**
     * 删除达人带货订单
     */
    @PreAuthorize("@ss.hasPermi('talent:order:remove')")
    @Log(title = "达人带货订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable Long[] orderIds) {
        return toAjax(talentOrderService.deleteTalentOrderByOrderIds(orderIds));
    }

    /**
     * 结算订单
     */
    @PreAuthorize("@ss.hasPermi('talent:order:settle')")
    @Log(title = "达人带货订单", businessType = BusinessType.UPDATE)
    @PutMapping("/settle/{orderId}")
    public AjaxResult settle(@PathVariable Long orderId) {
        return toAjax(talentOrderService.settleOrder(orderId));
    }

    /**
     * 批量结算订单
     */
    @PreAuthorize("@ss.hasPermi('talent:order:settle')")
    @Log(title = "达人带货订单", businessType = BusinessType.UPDATE)
    @PutMapping("/settleBatch")
    public AjaxResult settleBatch(@RequestBody Long[] orderIds) {
        return toAjax(talentOrderService.settleOrders(orderIds));
    }
}
