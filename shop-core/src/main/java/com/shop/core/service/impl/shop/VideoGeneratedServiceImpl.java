package com.shop.core.service.impl.shop;

import com.shop.core.domain.shop.VideoGenerated;
import com.shop.core.mapper.shop.VideoGeneratedMapper;
import com.shop.core.service.shop.IVideoGeneratedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 生成视频Service业务层处理
 *
 * @author shop
 */
@Service
public class VideoGeneratedServiceImpl implements IVideoGeneratedService {

    @Autowired
    private VideoGeneratedMapper videoGeneratedMapper;

    /**
     * 查询生成视频
     *
     * @param videoId 视频ID
     * @return 生成视频
     */
    @Override
    public VideoGenerated selectVideoGeneratedById(Long videoId) {
        return videoGeneratedMapper.selectVideoGeneratedById(videoId);
    }

    /**
     * 查询生成视频列表
     *
     * @param videoGenerated 生成视频
     * @return 视频集合
     */
    @Override
    public List<VideoGenerated> selectVideoGeneratedList(VideoGenerated videoGenerated) {
        return videoGeneratedMapper.selectVideoGeneratedList(videoGenerated);
    }

    /**
     * 新增生成视频
     *
     * @param videoGenerated 生成视频
     * @return 结果
     */
    @Override
    public int insertVideoGenerated(VideoGenerated videoGenerated) {
        return videoGeneratedMapper.insertVideoGenerated(videoGenerated);
    }

    /**
     * 修改生成视频
     *
     * @param videoGenerated 生成视频
     * @return 结果
     */
    @Override
    public int updateVideoGenerated(VideoGenerated videoGenerated) {
        return videoGeneratedMapper.updateVideoGenerated(videoGenerated);
    }

    /**
     * 批量删除生成视频
     *
     * @param videoIds 需要删除的视频ID
     * @return 结果
     */
    @Override
    public int deleteVideoGeneratedByIds(Long[] videoIds) {
        return videoGeneratedMapper.deleteVideoGeneratedByIds(videoIds);
    }

    /**
     * 删除生成视频信息
     *
     * @param videoId 视频ID
     * @return 结果
     */
    @Override
    public int deleteVideoGeneratedById(Long videoId) {
        return videoGeneratedMapper.deleteVideoGeneratedById(videoId);
    }
}
