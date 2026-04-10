package com.shop.core.service.shop;

import com.shop.core.domain.shop.VideoMaterial;

import java.util.List;

/**
 * 视频素材Service接口
 *
 * @author shop
 */
public interface IVideoMaterialService {

    /**
     * 查询视频素材
     *
     * @param materialId 素材ID
     * @return 视频素材
     */
    VideoMaterial selectVideoMaterialById(Long materialId);

    /**
     * 查询视频素材列表
     *
     * @param videoMaterial 视频素材
     * @return 素材集合
     */
    List<VideoMaterial> selectVideoMaterialList(VideoMaterial videoMaterial);

    /**
     * 新增视频素材
     *
     * @param videoMaterial 视频素材
     * @return 结果
     */
    int insertVideoMaterial(VideoMaterial videoMaterial);

    /**
     * 修改视频素材
     *
     * @param videoMaterial 视频素材
     * @return 结果
     */
    int updateVideoMaterial(VideoMaterial videoMaterial);

    /**
     * 批量删除视频素材
     *
     * @param materialIds 需要删除的素材ID
     * @return 结果
     */
    int deleteVideoMaterialByIds(Long[] materialIds);

    /**
     * 删除视频素材信息
     *
     * @param materialId 素材ID
     * @return 结果
     */
    int deleteVideoMaterialById(Long materialId);
}
