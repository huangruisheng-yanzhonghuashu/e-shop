package com.shop.web.controller.shop;

import java.util.List;
import java.util.Map;

import com.shop.core.domain.shop.DataAdDailyStats;
import com.shop.core.service.IShopDataAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.core.page.TableDataInfo;

/**
 * 投放数据分析Controller
 * 
 * @author shop
 */
@RestController
@RequestMapping("/shop/data/analysis")
public class ShopDataAnalysisController extends BaseController
{
    @Autowired
    private IShopDataAnalysisService dataAnalysisService;

    /**
     * 获取投放数据统计
     */
    @PreAuthorize("@ss.hasPermi('data:analysis:query')")
    @GetMapping("/stats")
    public AjaxResult getStats(
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate)
    {
        Map<String, Object> stats = dataAnalysisService.getAnalysisStats(startDate, endDate);
        return success(stats);
    }

    /**
     * 获取趋势数据
     */
    @PreAuthorize("@ss.hasPermi('data:analysis:query')")
    @GetMapping("/trend")
    public AjaxResult getTrendData(
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate)
    {
        Map<String, Object> trendData = dataAnalysisService.getTrendData(startDate, endDate);
        return success(trendData);
    }

    /**
     * 获取订单统计数据
     */
    @PreAuthorize("@ss.hasPermi('data:analysis:query')")
    @GetMapping("/order/stats")
    public AjaxResult getOrderStats(
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate)
    {
        Map<String, Object> stats = dataAnalysisService.getOrderStats(startDate, endDate);
        return success(stats);
    }

    /**
     * 获取订单列表
     */
    @PreAuthorize("@ss.hasPermi('data:analysis:query')")
    @GetMapping("/order/list")
    public TableDataInfo getOrderList(
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate)
    {
        startPage();
        List<Map<String, Object>> list = dataAnalysisService.getOrderList(startDate, endDate);
        return getDataTable(list);
    }

    /**
     * 获取收支统计数据
     */
    @PreAuthorize("@ss.hasPermi('data:analysis:query')")
    @GetMapping("/income/stats")
    public AjaxResult getIncomeStats(
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate)
    {
        Map<String, Object> stats = dataAnalysisService.getIncomeStats(startDate, endDate);
        return success(stats);
    }

    /**
     * 获取收支明细列表
     */
    @PreAuthorize("@ss.hasPermi('data:analysis:query')")
    @GetMapping("/income/list")
    public TableDataInfo getIncomeExpenseList(
            @RequestParam(value = "recordType", required = false) String recordType,
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate)
    {
        startPage();
        List<Map<String, Object>> list = dataAnalysisService.getIncomeExpenseList(recordType, startDate, endDate);
        return getDataTable(list);
    }

    /**
     * 查询投放数据每日统计列表
     */
    @PreAuthorize("@ss.hasPermi('data:analysis:query')")
    @GetMapping("/daily/list")
    public TableDataInfo list(DataAdDailyStats dataAdDailyStats)
    {
        startPage();
        List<DataAdDailyStats> list = dataAnalysisService.selectDataAdDailyStatsList(dataAdDailyStats);
        return getDataTable(list);
    }
}
