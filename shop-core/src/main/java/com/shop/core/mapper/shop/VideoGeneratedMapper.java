package com.shop.core.mapper.shop;

import com.shop.core.domain.shop.VideoGenerated;

import java.util.List;

/**
 * 生成视频Mapper接口
 *
 * @author shop
 */
public interface VideoGeneratedMapper {

    /**
     * 查询生成视频
     *
     * @param videoId 视频ID
     * @return 生成视频
     */
    VideoGenerated selectVideoGeneratedById(Long videoId);

    /**
     * 查询生成视频列表
     *
     * @param videoGenerated 生成视频
     * @return 视频集合
     */
    List<VideoGenerated> selectVideoGeneratedList(VideoGenerated videoGenerated);

    /**
     * 新增生成视频
     *
     * @param videoGenerated 生成视频
     * @return 结果
     */
    int insertVideoGenerated(VideoGenerated videoGenerated);

    /**
     * 修改生成视频
     *
     * @param videoGenerated 生成视频
     * @return 结果
     */
    int updateVideoGenerated(VideoGenerated videoGenerated);

    /**
     * 删除生成视频
     *
     * @param videoId 视频ID
     * @return 结果
     */
    int deleteVideoGeneratedById(Long videoId);

    /**
     * 批量删除生成视频
     *
     * @param videoIds 需要删除的数据ID
     * @return 结果
     */
    int deleteVideoGeneratedByIds(Long[] videoIds);
}
