package com.shop.core.mapper;

import java.util.List;

import com.shop.core.domain.ShopProduct;

/**
 * 选品信息Mapper接口
 * 
 * @author shop
 */

public interface ShopProductMapper 
{
    /**
     * 查询选品信息
     * 
     * @param productId 选品信息主键
     * @return 选品信息
     */
    public ShopProduct selectShopProductById(Long productId);

    /**
     * 查询选品信息列表
     * 
     * @param shopProduct 选品信息
     * @return 选品信息集合
     */
    public List<ShopProduct> selectShopProductList(ShopProduct shopProduct);

    /**
     * 新增选品信息
     * 
     * @param shopProduct 选品信息
     * @return 结果
     */
    public int insertShopProduct(ShopProduct shopProduct);

    /**
     * 修改选品信息
     * 
     * @param shopProduct 选品信息
     * @return 结果
     */
    public int updateShopProduct(ShopProduct shopProduct);

    /**
     * 删除选品信息
     * 
     * @param productId 选品信息主键
     * @return 结果
     */
    public int deleteShopProductById(Long productId);

    /**
     * 批量删除选品信息
     * 
     * @param productIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteShopProductByIds(Long[] productIds);
}
