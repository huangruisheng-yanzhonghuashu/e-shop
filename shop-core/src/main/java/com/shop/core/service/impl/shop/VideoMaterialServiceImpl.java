package com.shop.core.service.impl.shop;

import com.shop.core.domain.shop.VideoMaterial;
import com.shop.core.mapper.shop.VideoMaterialMapper;
import com.shop.core.service.shop.IVideoMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 视频素材Service业务层处理
 *
 * @author shop
 */
@Service
public class VideoMaterialServiceImpl implements IVideoMaterialService {

    @Autowired
    private VideoMaterialMapper videoMaterialMapper;

    /**
     * 查询视频素材
     *
     * @param materialId 素材ID
     * @return 视频素材
     */
    @Override
    public VideoMaterial selectVideoMaterialById(Long materialId) {
        return videoMaterialMapper.selectVideoMaterialById(materialId);
    }

    /**
     * 查询视频素材列表
     *
     * @param videoMaterial 视频素材
     * @return 素材集合
     */
    @Override
    public List<VideoMaterial> selectVideoMaterialList(VideoMaterial videoMaterial) {
        return videoMaterialMapper.selectVideoMaterialList(videoMaterial);
    }

    /**
     * 新增视频素材
     *
     * @param videoMaterial 视频素材
     * @return 结果
     */
    @Override
    public int insertVideoMaterial(VideoMaterial videoMaterial) {
        return videoMaterialMapper.insertVideoMaterial(videoMaterial);
    }

    /**
     * 修改视频素材
     *
     * @param videoMaterial 视频素材
     * @return 结果
     */
    @Override
    public int updateVideoMaterial(VideoMaterial videoMaterial) {
        return videoMaterialMapper.updateVideoMaterial(videoMaterial);
    }

    /**
     * 批量删除视频素材
     *
     * @param materialIds 需要删除的素材ID
     * @return 结果
     */
    @Override
    public int deleteVideoMaterialByIds(Long[] materialIds) {
        return videoMaterialMapper.deleteVideoMaterialByIds(materialIds);
    }

    /**
     * 删除视频素材信息
     *
     * @param materialId 素材ID
     * @return 结果
     */
    @Override
    public int deleteVideoMaterialById(Long materialId) {
        return videoMaterialMapper.deleteVideoMaterialById(materialId);
    }
}
