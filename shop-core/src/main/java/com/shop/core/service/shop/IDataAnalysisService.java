package com.shop.core.service.shop;

import java.util.List;
import java.util.Map;

import com.shop.core.domain.shop.DataAdDailyStats;

/**
 * 投放数据分析Service接口
 * 
 * @author shop
 */
public interface IDataAnalysisService
{
    /**
     * 获取投放数据统计
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计数据
     */
    public Map<String, Object> getAnalysisStats(String startDate, String endDate);

    /**
     * 获取趋势数据
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 趋势数据
     */
    public Map<String, Object> getTrendData(String startDate, String endDate);

    /**
     * 获取订单统计数据
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 订单统计
     */
    public Map<String, Object> getOrderStats(String startDate, String endDate);

    /**
     * 获取订单列表
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 订单列表
     */
    public List<Map<String, Object>> getOrderList(String startDate, String endDate);

    /**
     * 获取收支统计数据
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 收支统计
     */
    public Map<String, Object> getIncomeStats(String startDate, String endDate);

    /**
     * 获取收支明细列表
     * 
     * @param recordType 记录类型
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 收支明细列表
     */
    public List<Map<String, Object>> getIncomeExpenseList(String recordType, String startDate, String endDate);

    /**
     * 查询投放数据每日统计列表
     * 
     * @param dataAdDailyStats 投放数据每日统计
     * @return 投放数据每日统计集合
     */
    public List<DataAdDailyStats> selectDataAdDailyStatsList(DataAdDailyStats dataAdDailyStats);

    /**
     * 新增投放数据每日统计
     * 
     * @param dataAdDailyStats 投放数据每日统计
     * @return 结果
     */
    public int insertDataAdDailyStats(DataAdDailyStats dataAdDailyStats);

    /**
     * 修改投放数据每日统计
     * 
     * @param dataAdDailyStats 投放数据每日统计
     * @return 结果
     */
    public int updateDataAdDailyStats(DataAdDailyStats dataAdDailyStats);

    /**
     * 删除投放数据每日统计信息
     * 
     * @param statsId 投放数据每日统计主键
     * @return 结果
     */
    public int deleteDataAdDailyStatsById(Long statsId);
}
