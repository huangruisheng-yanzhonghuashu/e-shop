package com.shop.core.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shop.core.domain.shop.DataAdDailyStats;
import com.shop.core.mapper.shop.DataAdDailyStatsMapper;
import com.shop.core.service.IShopDataAnalysisService;

/**
 * 投放数据分析Service业务层处理
 * 
 * @author shop
 */
@Service
public class ShopDataAnalysisServiceImpl implements IShopDataAnalysisService
{
    @Autowired
    private DataAdDailyStatsMapper dataAdDailyStatsMapper;

    /**
     * 获取投放数据统计
     */
    @Override
    public Map<String, Object> getAnalysisStats(String startDate, String endDate)
    {
        Map<String, Object> stats = dataAdDailyStatsMapper.selectSummaryStats(startDate, endDate);
        if (stats == null) {
            stats = new HashMap<>();
        }
        // 确保数值类型正确
        stats.put("totalSpend", stats.getOrDefault("totalSpend", BigDecimal.ZERO));
        stats.put("avgCompletionRate", stats.getOrDefault("avgCompletionRate", BigDecimal.ZERO));
        stats.put("totalOrders", stats.getOrDefault("totalOrders", 0));
        stats.put("commissionIncome", stats.getOrDefault("commissionIncome", BigDecimal.ZERO));
        stats.put("avgRoi", stats.getOrDefault("avgRoi", BigDecimal.ZERO));
        return stats;
    }

    /**
     * 获取趋势数据
     */
    @Override
    public Map<String, Object> getTrendData(String startDate, String endDate)
    {
        Map<String, Object> trendData = new HashMap<>();
        
        // 查询统计数据
        List<DataAdDailyStats> statsList = dataAdDailyStatsMapper.selectStatsByDateRange(startDate, endDate);
        
        // 如果没有数据，生成空数据
        if (statsList == null || statsList.isEmpty()) {
            List<String> dates = new ArrayList<>();
            List<BigDecimal> spend = new ArrayList<>();
            List<BigDecimal> income = new ArrayList<>();
            List<BigDecimal> roi = new ArrayList<>();
            
            // 默认生成7天空数据
            String[] mockDates = {"04-01", "04-02", "04-03", "04-04", "04-05", "04-06", "04-07"};
            for (String date : mockDates) {
                dates.add(date);
                spend.add(BigDecimal.ZERO);
                income.add(BigDecimal.ZERO);
                roi.add(BigDecimal.ZERO);
            }
            
            trendData.put("dates", dates);
            trendData.put("spend", spend);
            trendData.put("income", income);
            trendData.put("roi", roi);
        } else {
            List<String> dates = new ArrayList<>();
            List<BigDecimal> spend = new ArrayList<>();
            List<BigDecimal> income = new ArrayList<>();
            List<BigDecimal> roi = new ArrayList<>();
            
            for (DataAdDailyStats stats : statsList) {
                dates.add(stats.getStatDate().toString().substring(5)); // 取MM-dd格式
                spend.add(stats.getSpendAmount() != null ? stats.getSpendAmount() : BigDecimal.ZERO);
                income.add(stats.getCommissionAmount() != null ? stats.getCommissionAmount() : BigDecimal.ZERO);
                roi.add(stats.getRoi() != null ? stats.getRoi() : BigDecimal.ZERO);
            }
            
            trendData.put("dates", dates);
            trendData.put("spend", spend);
            trendData.put("income", income);
            trendData.put("roi", roi);
        }
        
        return trendData;
    }

    /**
     * 获取订单统计数据
     */
    @Override
    public Map<String, Object> getOrderStats(String startDate, String endDate)
    {
        Map<String, Object> stats = new HashMap<>();
        
        // 从每日统计数据汇总订单数据
        Map<String, Object> summaryStats = dataAdDailyStatsMapper.selectSummaryStats(startDate, endDate);
        
        int totalOrders = summaryStats != null ? ((Number) summaryStats.getOrDefault("totalOrders", 0)).intValue() : 0;
        BigDecimal commissionIncome = summaryStats != null ? (BigDecimal) summaryStats.getOrDefault("commissionIncome", BigDecimal.ZERO) : BigDecimal.ZERO;
        
        // 计算平均客单价（模拟：假设客单价为订单金额的15倍，佣金比例为15%）
        BigDecimal avgOrderAmount = totalOrders > 0 ? 
            commissionIncome.multiply(new BigDecimal("6.67")).divide(new BigDecimal(totalOrders), 2, RoundingMode.HALF_UP) : 
            BigDecimal.ZERO;
        
        // 模拟退款数据（约5%的退款率）
        int refundOrders = (int) Math.round(totalOrders * 0.05);
        BigDecimal refundRate = totalOrders > 0 ? 
            new BigDecimal(refundOrders * 100).divide(new BigDecimal(totalOrders), 2, RoundingMode.HALF_UP) : 
            BigDecimal.ZERO;
        
        stats.put("totalOrders", totalOrders);
        stats.put("totalAmount", commissionIncome.multiply(new BigDecimal("6.67")).setScale(2, RoundingMode.HALF_UP));
        stats.put("avgOrderAmount", avgOrderAmount);
        stats.put("refundOrders", refundOrders);
        stats.put("refundRate", refundRate);
        stats.put("orderTrend", 12.5);
        stats.put("amountTrend", 8.3);
        
        return stats;
    }

    /**
     * 获取订单列表
     */
    @Override
    public List<Map<String, Object>> getOrderList(String startDate, String endDate)
    {
        List<Map<String, Object>> orderList = new ArrayList<>();
        
        // 模拟订单数据
        String[][] mockOrders = {
            {"DD202504010001", "智能降噪蓝牙耳机", "douyin", "299.00", "59.80", "3", "2025-04-01 14:30:00"},
            {"DD202504010002", "智能降噪蓝牙耳机", "douyin", "299.00", "59.80", "3", "2025-04-01 15:20:00"},
            {"DD202504020001", "智能降噪蓝牙耳机", "douyin", "299.00", "59.80", "3", "2025-04-02 09:15:00"},
            {"DD202504010003", "便携折叠按摩椅", "douyin", "1999.00", "299.85", "3", "2025-04-01 16:00:00"},
            {"DD202504020002", "便携折叠按摩椅", "douyin", "1999.00", "299.85", "3", "2025-04-02 10:30:00"},
            {"KS202504010001", "智能运动手表", "kuaishou", "499.00", "74.85", "3", "2025-04-01 11:20:00"},
            {"KS202504020001", "智能运动手表", "kuaishou", "499.00", "74.85", "3", "2025-04-02 14:10:00"},
            {"XHS202504030001", "家用空气净化器", "xiaohongshu", "799.00", "119.85", "3", "2025-04-03 20:00:00"},
            {"DD202504050001", "超声波电动牙刷", "douyin", "299.00", "44.85", "3", "2025-04-05 19:30:00"},
            {"DD202504060001", "超声波电动牙刷", "douyin", "299.00", "44.85", "3", "2025-04-06 20:15:00"}
        };
        
        for (String[] order : mockOrders) {
            Map<String, Object> orderMap = new HashMap<>();
            orderMap.put("orderNo", order[0]);
            orderMap.put("productName", order[1]);
            orderMap.put("platform", order[2]);
            orderMap.put("orderAmount", order[3]);
            orderMap.put("commissionAmount", order[4]);
            orderMap.put("orderStatus", order[5]);
            orderMap.put("orderTime", order[6]);
            orderList.add(orderMap);
        }
        
        return orderList;
    }

    /**
     * 获取收支统计数据
     */
    @Override
    public Map<String, Object> getIncomeStats(String startDate, String endDate)
    {
        Map<String, Object> stats = new HashMap<>();
        
        // 从每日统计数据获取
        Map<String, Object> summaryStats = dataAdDailyStatsMapper.selectSummaryStats(startDate, endDate);
        
        BigDecimal totalSpend = summaryStats != null ? (BigDecimal) summaryStats.getOrDefault("totalSpend", BigDecimal.ZERO) : BigDecimal.ZERO;
        BigDecimal commissionIncome = summaryStats != null ? (BigDecimal) summaryStats.getOrDefault("commissionIncome", BigDecimal.ZERO) : BigDecimal.ZERO;
        
        // 总收入 = 佣金收入
        BigDecimal totalIncome = commissionIncome;
        // 总支出 = 投放金额
        BigDecimal totalExpense = totalSpend;
        // 净收益
        BigDecimal netProfit = totalIncome.subtract(totalExpense);
        
        stats.put("totalIncome", totalIncome);
        stats.put("totalExpense", totalExpense);
        stats.put("netProfit", netProfit);
        
        return stats;
    }

    /**
     * 获取收支明细列表
     */
    @Override
    public List<Map<String, Object>> getIncomeExpenseList(String recordType, String startDate, String endDate)
    {
        List<Map<String, Object>> detailList = new ArrayList<>();
        
        // 模拟收支明细数据
        Object[][] mockDetails = {
            {"1", "commission", "720.00", "douyin", "蓝牙耳机订单佣金收入-2025-04-01", "2025-04-01"},
            {"1", "commission", "900.00", "douyin", "蓝牙耳机订单佣金收入-2025-04-02", "2025-04-02"},
            {"1", "commission", "1200.00", "douyin", "按摩椅订单佣金收入-2025-04-01", "2025-04-01"},
            {"2", "ad_spend", "714.29", "douyin", "蓝牙耳机广告投放-2025-04-01", "2025-04-01"},
            {"2", "ad_spend", "714.29", "douyin", "蓝牙耳机广告投放-2025-04-02", "2025-04-02"},
            {"2", "ad_spend", "1142.86", "douyin", "按摩椅广告投放-2025-04-01", "2025-04-01"},
            {"1", "commission", "375.00", "kuaishou", "智能手表订单佣金收入-2025-04-01", "2025-04-01"},
            {"2", "ad_spend", "500.00", "kuaishou", "智能手表广告投放-2025-04-01", "2025-04-01"},
        };
        
        for (Object[] detail : mockDetails) {
            // 如果指定了类型，则过滤
            if (recordType != null && !recordType.isEmpty() && !recordType.equals(detail[0])) {
                continue;
            }
            
            Map<String, Object> detailMap = new HashMap<>();
            detailMap.put("recordType", detail[0]);
            detailMap.put("category", detail[1]);
            detailMap.put("amount", detail[2]);
            detailMap.put("platform", detail[3]);
            detailMap.put("description", detail[4]);
            detailMap.put("recordDate", detail[5]);
            detailList.add(detailMap);
        }
        
        return detailList;
    }

    /**
     * 查询投放数据每日统计列表
     */
    @Override
    public List<DataAdDailyStats> selectDataAdDailyStatsList(DataAdDailyStats dataAdDailyStats)
    {
        return dataAdDailyStatsMapper.selectDataAdDailyStatsList(dataAdDailyStats);
    }

    /**
     * 新增投放数据每日统计
     */
    @Override
    public int insertDataAdDailyStats(DataAdDailyStats dataAdDailyStats)
    {
        return dataAdDailyStatsMapper.insertDataAdDailyStats(dataAdDailyStats);
    }

    /**
     * 修改投放数据每日统计
     */
    @Override
    public int updateDataAdDailyStats(DataAdDailyStats dataAdDailyStats)
    {
        return dataAdDailyStatsMapper.updateDataAdDailyStats(dataAdDailyStats);
    }

    /**
     * 删除投放数据每日统计信息
     */
    @Override
    public int deleteDataAdDailyStatsById(Long statsId)
    {
        return dataAdDailyStatsMapper.deleteDataAdDailyStatsById(statsId);
    }
}
