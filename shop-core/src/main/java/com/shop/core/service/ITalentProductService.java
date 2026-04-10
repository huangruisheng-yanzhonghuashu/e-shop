package com.shop.core.service;

import com.shop.core.domain.talent.TalentProduct;

import java.util.List;

/**
 * 达人选品关联Service接口
 *
 * @author shop
 * @date 2024-01-01
 */
public interface ITalentProductService {
    /**
     * 查询达人选品关联
     *
     * @param id 达人选品关联主键
     * @return 达人选品关联
     */
    public TalentProduct selectTalentProductById(Long id);

    /**
     * 查询达人选品关联列表
     *
     * @param talentProduct 达人选品关联
     * @return 达人选品关联集合
     */
    public List<TalentProduct> selectTalentProductList(TalentProduct talentProduct);

    /**
     * 新增达人选品关联
     *
     * @param talentProduct 达人选品关联
     * @return 结果
     */
    public int insertTalentProduct(TalentProduct talentProduct);

    /**
     * 修改达人选品关联
     *
     * @param talentProduct 达人选品关联
     * @return 结果
     */
    public int updateTalentProduct(TalentProduct talentProduct);

    /**
     * 批量删除达人选品关联
     *
     * @param ids 需要删除的达人选品关联主键集合
     * @return 结果
     */
    public int deleteTalentProductByIds(Long[] ids);

    /**
     * 删除达人选品关联信息
     *
     * @param id 达人选品关联主键
     * @return 结果
     */
    public int deleteTalentProductById(Long id);

    /**
     * 根据达人ID删除选品关联
     *
     * @param talentId 达人ID
     * @return 结果
     */
    public int deleteTalentProductByTalentId(Long talentId);

    /**
     * 校验达人选品是否已存在
     *
     * @param talentProduct 达人选品关联
     * @return 结果
     */
    public String checkTalentProductUnique(TalentProduct talentProduct);
}
