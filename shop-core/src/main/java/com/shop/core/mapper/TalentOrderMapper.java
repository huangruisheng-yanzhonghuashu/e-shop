package com.shop.core.mapper;

import com.shop.core.domain.talent.TalentOrder;

import java.util.List;

/**
 * 达人带货订单Mapper接口
 *
 * @author shop
 * @date 2024-01-01
 */
public interface TalentOrderMapper {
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
     * 删除达人带货订单
     *
     * @param orderId 达人带货订单主键
     * @return 结果
     */
    public int deleteTalentOrderByOrderId(Long orderId);

    /**
     * 批量删除达人带货订单
     *
     * @param orderIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTalentOrderByOrderIds(Long[] orderIds);
}
