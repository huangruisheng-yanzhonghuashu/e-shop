package com.shop.core.service;

import com.shop.core.domain.talent.TalentOrder;

import java.util.List;

/**
 * 达人带货订单Service接口
 *
 * @author shop
 * @date 2024-01-01
 */
public interface ITalentOrderService {
    /**
     * 查询达人带货订单
     *
     * @param orderId 达人带货订单主键
     * @return 达人带货订单
     */
    public TalentOrder selectTalentOrderByOrderId(Long orderId);

    /**
     * 查询达人带货订单列表
     *
     * @param talentOrder 达人带货订单
     * @return 达人带货订单集合
     */
    public List<TalentOrder> selectTalentOrderList(TalentOrder talentOrder);

    /**
     * 新增达人带货订单
     *
     * @param talentOrder 达人带货订单
     * @return 结果
     */
    public int insertTalentOrder(TalentOrder talentOrder);

    /**
     * 修改达人带货订单
     *
     * @param talentOrder 达人带货订单
     * @return 结果
     */
    public int updateTalentOrder(TalentOrder talentOrder);

    /**
     * 批量删除达人带货订单
     *
     * @param orderIds 需要删除的达人带货订单主键集合
     * @return 结果
     */
    public int deleteTalentOrderByOrderIds(Long[] orderIds);

    /**
     * 删除达人带货订单信息
     *
     * @param orderId 达人带货订单主键
     * @return 结果
     */
    public int deleteTalentOrderByOrderId(Long orderId);

    /**
     * 结算订单
     *
     * @param orderId 订单ID
     * @return 结果
     */
    public int settleOrder(Long orderId);

    /**
     * 批量结算订单
     *
     * @param orderIds 订单ID集合
     * @return 结果
     */
    public int settleOrders(Long[] orderIds);
}
