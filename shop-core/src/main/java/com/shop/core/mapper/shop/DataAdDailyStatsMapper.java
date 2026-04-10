package com.shop.core.mapper.shop;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.shop.core.domain.shop.DataAdDailyStats;

/**
 * 投放数据每日统计Mapper接口
 * 
 * @author shop
 */
public interface DataAdDailyStatsMapper
{
    /**
     * 查询投放数据每日统计列表
     * 
     * @param dataAdDailyStats 投放数据每日统计
     * @return 投放数据每日统计集合
     */
    public List<DataAdDailyStats> selectDataAdDailyStatsList(DataAdDailyStats dataAdDailyStats);

    /**
     * 根据日期范围查询统计数据
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计数据列表
     */
    public List<DataAdDailyStats> selectStatsByDateRange(@Param("startDate") String startDate, @Param("endDate") String endDate);

    /**
     * 查询汇总统计数据
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 汇总统计
     */
    public Map<String, Object> selectSummaryStats(@Param("startDate") String startDate, @Param("endDate") String endDate);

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
     * 删除投放数据每日统计
     * 
     * @param statsId 投放数据每日统计主键
     * @return 结果
     */
    public int deleteDataAdDailyStatsById(Long statsId);
}
