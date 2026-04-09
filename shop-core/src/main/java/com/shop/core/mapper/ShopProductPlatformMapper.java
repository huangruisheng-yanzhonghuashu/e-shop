package com.shop.core.mapper;

import java.util.List;

import com.shop.core.domain.ShopProductPlatform;

/**
 * 商品来源平台Mapper接口
 * 
 * @author shop
 */

public interface ShopProductPlatformMapper 
{
    /**
     * 查询商品来源平台
     * 
     * @param platformId 商品来源平台主键
     * @return 商品来源平台
     */
    public ShopProductPlatform selectShopProductPlatformById(Long platformId);

    /**
     * 查询商品来源平台列表
     * 
     * @param shopProductPlatform 商品来源平台
     * @return 商品来源平台集合
     */
    public List<ShopProductPlatform> selectShopProductPlatformList(ShopProductPlatform shopProductPlatform);

    /**
     * 新增商品来源平台
     * 
     * @param shopProductPlatform 商品来源平台
     * @return 结果
     */
    public int insertShopProductPlatform(ShopProductPlatform shopProductPlatform);

    /**
     * 修改商品来源平台
     * 
     * @param shopProductPlatform 商品来源平台
     * @return 结果
     */
    public int updateShopProductPlatform(ShopProductPlatform shopProductPlatform);

    /**
     * 删除商品来源平台
     * 
     * @param platformId 商品来源平台主键
     * @return 结果
     */
    public int deleteShopProductPlatformById(Long platformId);

    /**
     * 批量删除商品来源平台
     * 
     * @param platformIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteShopProductPlatformByIds(Long[] platformIds);
}
