package com.shop.core.service.impl;

import com.shop.common.utils.StringUtils;
import com.shop.core.domain.talent.TalentProduct;
import com.shop.core.mapper.TalentProductMapper;
import com.shop.core.service.ITalentProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 达人选品关联Service业务层处理
 *
 * @author shop
 * @date 2024-01-01
 */
@Service
public class TalentProductServiceImpl implements ITalentProductService {

    @Autowired
    private TalentProductMapper talentProductMapper;

    /**
     * 查询达人选品关联
     *
     * @param id 达人选品关联主键
     * @return 达人选品关联
     */
    @Override
    public TalentProduct selectTalentProductById(Long id) {
        return talentProductMapper.selectTalentProductById(id);
    }

    /**
     * 查询达人选品关联列表
     *
     * @param talentProduct 达人选品关联
     * @return 达人选品关联
     */
    @Override
    public List<TalentProduct> selectTalentProductList(TalentProduct talentProduct) {
        return talentProductMapper.selectTalentProductList(talentProduct);
    }

    /**
     * 新增达人选品关联
     *
     * @param talentProduct 达人选品关联
     * @return 结果
     */
    @Override
    public int insertTalentProduct(TalentProduct talentProduct) {
        return talentProductMapper.insertTalentProduct(talentProduct);
    }

    /**
     * 修改达人选品关联
     *
     * @param talentProduct 达人选品关联
     * @return 结果
     */
    @Override
    public int updateTalentProduct(TalentProduct talentProduct) {
        return talentProductMapper.updateTalentProduct(talentProduct);
    }

    /**
     * 批量删除达人选品关联
     *
     * @param ids 需要删除的达人选品关联主键
     * @return 结果
     */
    @Override
    public int deleteTalentProductByIds(Long[] ids) {
        return talentProductMapper.deleteTalentProductByIds(ids);
    }

    /**
     * 删除达人选品关联信息
     *
     * @param id 达人选品关联主键
     * @return 结果
     */
    @Override
    public int deleteTalentProductById(Long id) {
        return talentProductMapper.deleteTalentProductById(id);
    }

    /**
     * 根据达人ID删除选品关联
     *
     * @param talentId 达人ID
     * @return 结果
     */
    @Override
    public int deleteTalentProductByTalentId(Long talentId) {
        return talentProductMapper.deleteTalentProductByTalentId(talentId);
    }

    /**
     * 校验达人选品是否已存在
     *
     * @param talentProduct 达人选品关联
     * @return 结果
     */
    @Override
    public String checkTalentProductUnique(TalentProduct talentProduct) {
        Long id = StringUtils.isNull(talentProduct.getId()) ? -1L : talentProduct.getId();
        TalentProduct info = talentProductMapper.checkTalentProductUnique(talentProduct.getTalentId(), talentProduct.getProductId());
        if (StringUtils.isNotNull(info) && info.getId().longValue() != id.longValue()) {
            return "该达人已添加此商品";
        }
        return "0";
    }
}
