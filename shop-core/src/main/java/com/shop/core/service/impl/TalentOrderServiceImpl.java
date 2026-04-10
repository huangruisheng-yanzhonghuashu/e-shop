package com.shop.core.service.impl;

import com.shop.common.utils.DateUtils;
import com.shop.core.domain.talent.TalentOrder;
import com.shop.core.mapper.TalentOrderMapper;
import com.shop.core.service.ITalentOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 达人带货订单Service业务层处理
 *
 * @author shop
 * @date 2024-01-01
 */
@Service
public class TalentOrderServiceImpl implements ITalentOrderService {

    @Autowired
    private TalentOrderMapper talentOrderMapper;

    /**
     * 查询达人带货订单
     *
     * @param orderId 达人带货订单主键
     * @return 达人带货订单
     */
    @Override
    public TalentOrder selectTalentOrderByOrderId(Long orderId) {
        return talentOrderMapper.selectTalentOrderByOrderId(orderId);
    }

    /**
     * 查询达人带货订单列表
     *
     * @param talentOrder 达人带货订单
     * @return 达人带货订单
     */
    @Override
    public List<TalentOrder> selectTalentOrderList(TalentOrder talentOrder) {
        return talentOrderMapper.selectTalentOrderList(talentOrder);
    }

    /**
     * 新增达人带货订单
     *
     * @param talentOrder 达人带货订单
     * @return 结果
     */
    @Override
    public int insertTalentOrder(TalentOrder talentOrder) {
        return talentOrderMapper.insertTalentOrder(talentOrder);
    }

    /**
     * 修改达人带货订单
     *
     * @param talentOrder 达人带货订单
     * @return 结果
     */
    @Override
    public int updateTalentOrder(TalentOrder talentOrder) {
        return talentOrderMapper.updateTalentOrder(talentOrder);
    }

    /**
     * 批量删除达人带货订单
     *
     * @param orderIds 需要删除的达人带货订单主键
     * @return 结果
     */
    @Override
    public int deleteTalentOrderByOrderIds(Long[] orderIds) {
        return talentOrderMapper.deleteTalentOrderByOrderIds(orderIds);
    }

    /**
     * 删除达人带货订单信息
     *
     * @param orderId 达人带货订单主键
     * @return 结果
     */
    @Override
    public int deleteTalentOrderByOrderId(Long orderId) {
        return talentOrderMapper.deleteTalentOrderByOrderId(orderId);
    }

    /**
     * 结算订单
     *
     * @param orderId 订单ID
     * @return 结果
     */
    @Override
    public int settleOrder(Long orderId) {
        TalentOrder order = new TalentOrder();
        order.setOrderId(orderId);
        order.setOrderStatus("1");
        order.setSettleTime(DateUtils.getNowDate());
        return talentOrderMapper.updateTalentOrder(order);
    }

    /**
     * 批量结算订单
     *
     * @param orderIds 订单ID集合
     * @return 结果
     */
    @Override
    public int settleOrders(Long[] orderIds) {
        Date now = DateUtils.getNowDate();
        int count = 0;
        for (Long orderId : orderIds) {
            TalentOrder order = new TalentOrder();
            order.setOrderId(orderId);
            order.setOrderStatus("1");
            order.setSettleTime(now);
            count += talentOrderMapper.updateTalentOrder(order);
        }
        return count;
    }
}
