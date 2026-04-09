package com.shop.core.service.impl;

import java.util.List;

import com.shop.core.domain.ShopProductPlatform;
import com.shop.core.mapper.ShopProductPlatformMapper;
import com.shop.core.service.IShopProductPlatformService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 商品来源平台Service业务层处理
 * 
 * @author shop
 */
@Service
public class ShopProductPlatformServiceImpl implements IShopProductPlatformService
{
    @Autowired
    private ShopProductPlatformMapper shopProductPlatformMapper;

    /**
     * 查询商品来源平台
     * 
     * @param platformId 商品来源平台主键
     * @return 商品来源平台
     */
    @Override
    public ShopProductPlatform selectShopProductPlatformById(Long platformId)
    {
        return shopProductPlatformMapper.selectShopProductPlatformById(platformId);
    }

    /**
     * 查询商品来源平台列表
     * 
     * @param shopProductPlatform 商品来源平台
     * @return 商品来源平台集合
     */
    @Override
    public List<ShopProductPlatform> selectShopProductPlatformList(ShopProductPlatform shopProductPlatform)
    {
        return shopProductPlatformMapper.selectShopProductPlatformList(shopProductPlatform);
    }

    /**
     * 新增商品来源平台
     * 
     * @param shopProductPlatform 商品来源平台
     * @return 结果
     */
    @Override
    public int insertShopProductPlatform(ShopProductPlatform shopProductPlatform)
    {
        return shopProductPlatformMapper.insertShopProductPlatform(shopProductPlatform);
    }

    /**
     * 修改商品来源平台
     * 
     * @param shopProductPlatform 商品来源平台
     * @return 结果
     */
    @Override
    public int updateShopProductPlatform(ShopProductPlatform shopProductPlatform)
    {
        return shopProductPlatformMapper.updateShopProductPlatform(shopProductPlatform);
    }

    /**
     * 批量删除商品来源平台
     * 
     * @param platformIds 需要删除的商品来源平台主键集合
     * @return 结果
     */
    @Override
    public int deleteShopProductPlatformByIds(Long[] platformIds)
    {
        return shopProductPlatformMapper.deleteShopProductPlatformByIds(platformIds);
    }

    /**
     * 删除商品来源平台信息
     * 
     * @param platformId 商品来源平台主键
     * @return 结果
     */
    @Override
    public int deleteShopProductPlatformById(Long platformId)
    {
        return shopProductPlatformMapper.deleteShopProductPlatformById(platformId);
    }
}
