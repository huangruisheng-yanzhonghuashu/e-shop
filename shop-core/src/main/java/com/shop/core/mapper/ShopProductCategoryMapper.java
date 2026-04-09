package com.shop.core.mapper;

import java.util.List;

import com.shop.core.domain.ShopProductCategory;

/**
 * 商品分类Mapper接口
 * 
 * @author shop
 */

public interface ShopProductCategoryMapper 
{
    /**
     * 查询商品分类
     * 
     * @param categoryId 商品分类主键
     * @return 商品分类
     */
    public ShopProductCategory selectShopProductCategoryById(Long categoryId);

    /**
     * 查询商品分类列表
     * 
     * @param shopProductCategory 商品分类
     * @return 商品分类集合
     */
    public List<ShopProductCategory> selectShopProductCategoryList(ShopProductCategory shopProductCategory);

    /**
     * 新增商品分类
     * 
     * @param shopProductCategory 商品分类
     * @return 结果
     */
    public int insertShopProductCategory(ShopProductCategory shopProductCategory);

    /**
     * 修改商品分类
     * 
     * @param shopProductCategory 商品分类
     * @return 结果
     */
    public int updateShopProductCategory(ShopProductCategory shopProductCategory);

    /**
     * 删除商品分类
     * 
     * @param categoryId 商品分类主键
     * @return 结果
     */
    public int deleteShopProductCategoryById(Long categoryId);

    /**
     * 批量删除商品分类
     * 
     * @param categoryIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteShopProductCategoryByIds(Long[] categoryIds);
}
