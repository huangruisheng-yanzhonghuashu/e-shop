package com.shop.core.service.impl;

import java.util.List;

import com.shop.core.domain.ShopProduct;
import com.shop.core.mapper.ShopProductMapper;
import com.shop.core.service.IShopProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 选品信息Service业务层处理
 * 
 * @author shop
 */
@Service
public class ShopProductServiceImpl implements IShopProductService
{
    @Autowired
    private ShopProductMapper shopProductMapper;

    /**
     * 查询选品信息
     * 
     * @param productId 选品信息主键
     * @return 选品信息
     */
    @Override
    public ShopProduct selectShopProductById(Long productId)
    {
        return shopProductMapper.selectShopProductById(productId);
    }

    /**
     * 查询选品信息列表
     * 
     * @param shopProduct 选品信息
     * @return 选品信息集合
     */
    @Override
    public List<ShopProduct> selectShopProductList(ShopProduct shopProduct)
    {
        return shopProductMapper.selectShopProductList(shopProduct);
    }

    /**
     * 新增选品信息
     * 
     * @param shopProduct 选品信息
     * @return 结果
     */
    @Override
    public int insertShopProduct(ShopProduct shopProduct)
    {
        return shopProductMapper.insertShopProduct(shopProduct);
    }

    /**
     * 修改选品信息
     * 
     * @param shopProduct 选品信息
     * @return 结果
     */
    @Override
    public int updateShopProduct(ShopProduct shopProduct)
    {
        return shopProductMapper.updateShopProduct(shopProduct);
    }

    /**
     * 批量删除选品信息
     * 
     * @param productIds 需要删除的选品信息主键集合
     * @return 结果
     */
    @Override
    public int deleteShopProductByIds(Long[] productIds)
    {
        return shopProductMapper.deleteShopProductByIds(productIds);
    }

    /**
     * 删除选品信息信息
     * 
     * @param productId 选品信息主键
     * @return 结果
     */
    @Override
    public int deleteShopProductById(Long productId)
    {
        return shopProductMapper.deleteShopProductById(productId);
    }
}
