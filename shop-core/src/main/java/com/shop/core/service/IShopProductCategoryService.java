package com.shop.core.service;

import java.util.List;
import com.shop.core.domain.ShopProductCategory;

/**
 * 商品分类Service接口
 * 
 * @author shop
 */
public interface IShopProductCategoryService 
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
     * 批量删除商品分类
     * 
     * @param categoryIds 需要删除的商品分类主键集合
     * @return 结果
     */
    public int deleteShopProductCategoryByIds(Long[] categoryIds);

    /**
     * 删除商品分类信息
     * 
     * @param categoryId 商品分类主键
     * @return 结果
     */
    public int deleteShopProductCategoryById(Long categoryId);
}
