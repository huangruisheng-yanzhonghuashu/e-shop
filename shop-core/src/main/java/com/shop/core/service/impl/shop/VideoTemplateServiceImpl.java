package com.shop.core.service.impl.shop;

import com.shop.core.domain.shop.VideoTemplate;
import com.shop.core.mapper.shop.VideoTemplateMapper;
import com.shop.core.service.shop.IVideoTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 视频模板Service业务层处理
 *
 * @author shop
 */
@Service
public class VideoTemplateServiceImpl implements IVideoTemplateService {

    @Autowired
    private VideoTemplateMapper videoTemplateMapper;

    /**
     * 查询视频模板
     *
     * @param templateId 模板ID
     * @return 视频模板
     */
    @Override
    public VideoTemplate selectVideoTemplateById(Long templateId) {
        return videoTemplateMapper.selectVideoTemplateById(templateId);
    }

    /**
     * 查询视频模板列表
     *
     * @param videoTemplate 视频模板
     * @return 模板集合
     */
    @Override
    public List<VideoTemplate> selectVideoTemplateList(VideoTemplate videoTemplate) {
        return videoTemplateMapper.selectVideoTemplateList(videoTemplate);
    }

    /**
     * 新增视频模板
     *
     * @param videoTemplate 视频模板
     * @return 结果
     */
    @Override
    public int insertVideoTemplate(VideoTemplate videoTemplate) {
        return videoTemplateMapper.insertVideoTemplate(videoTemplate);
    }

    /**
     * 修改视频模板
     *
     * @param videoTemplate 视频模板
     * @return 结果
     */
    @Override
    public int updateVideoTemplate(VideoTemplate videoTemplate) {
        return videoTemplateMapper.updateVideoTemplate(videoTemplate);
    }

    /**
     * 批量删除视频模板
     *
     * @param templateIds 需要删除的模板ID
     * @return 结果
     */
    @Override
    public int deleteVideoTemplateByIds(Long[] templateIds) {
        return videoTemplateMapper.deleteVideoTemplateByIds(templateIds);
    }

    /**
     * 删除视频模板信息
     *
     * @param templateId 模板ID
     * @return 结果
     */
    @Override
    public int deleteVideoTemplateById(Long templateId) {
        return videoTemplateMapper.deleteVideoTemplateById(templateId);
    }
}
