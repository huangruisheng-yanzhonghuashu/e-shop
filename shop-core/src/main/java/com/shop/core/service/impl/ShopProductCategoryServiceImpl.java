package com.shop.core.service.impl;

import java.util.List;

import com.shop.core.domain.ShopProductCategory;
import com.shop.core.mapper.ShopProductCategoryMapper;
import com.shop.core.service.IShopProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 商品分类Service业务层处理
 * 
 * @author shop
 */
@Service
public class ShopProductCategoryServiceImpl implements IShopProductCategoryService
{
    @Autowired
    private ShopProductCategoryMapper shopProductCategoryMapper;

    /**
     * 查询商品分类
     * 
     * @param categoryId 商品分类主键
     * @return 商品分类
     */
    @Override
    public ShopProductCategory selectShopProductCategoryById(Long categoryId)
    {
        return shopProductCategoryMapper.selectShopProductCategoryById(categoryId);
    }

    /**
     * 查询商品分类列表
     * 
     * @param shopProductCategory 商品分类
     * @return 商品分类集合
     */
    @Override
    public List<ShopProductCategory> selectShopProductCategoryList(ShopProductCategory shopProductCategory)
    {
        return shopProductCategoryMapper.selectShopProductCategoryList(shopProductCategory);
    }

    /**
     * 新增商品分类
     * 
     * @param shopProductCategory 商品分类
     * @return 结果
     */
    @Override
    public int insertShopProductCategory(ShopProductCategory shopProductCategory)
    {
        return shopProductCategoryMapper.insertShopProductCategory(shopProductCategory);
    }

    /**
     * 修改商品分类
     * 
     * @param shopProductCategory 商品分类
     * @return 结果
     */
    @Override
    public int updateShopProductCategory(ShopProductCategory shopProductCategory)
    {
        return shopProductCategoryMapper.updateShopProductCategory(shopProductCategory);
    }

    /**
     * 批量删除商品分类
     * 
     * @param categoryIds 需要删除的商品分类主键集合
     * @return 结果
     */
    @Override
    public int deleteShopProductCategoryByIds(Long[] categoryIds)
    {
        return shopProductCategoryMapper.deleteShopProductCategoryByIds(categoryIds);
    }

    /**
     * 删除商品分类信息
     * 
     * @param categoryId 商品分类主键
     * @return 结果
     */
    @Override
    public int deleteShopProductCategoryById(Long categoryId)
    {
        return shopProductCategoryMapper.deleteShopProductCategoryById(categoryId);
    }
}
