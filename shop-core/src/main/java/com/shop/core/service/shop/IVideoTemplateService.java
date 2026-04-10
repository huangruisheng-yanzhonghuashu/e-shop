package com.shop.core.service.shop;

import com.shop.core.domain.shop.VideoTemplate;

import java.util.List;

/**
 * 视频模板Service接口
 *
 * @author shop
 */
public interface IVideoTemplateService {

    /**
     * 查询视频模板
     *
     * @param templateId 模板ID
     * @return 视频模板
     */
    VideoTemplate selectVideoTemplateById(Long templateId);

    /**
     * 查询视频模板列表
     *
     * @param videoTemplate 视频模板
     * @return 模板集合
     */
    List<VideoTemplate> selectVideoTemplateList(VideoTemplate videoTemplate);

    /**
     * 新增视频模板
     *
     * @param videoTemplate 视频模板
     * @return 结果
     */
    int insertVideoTemplate(VideoTemplate videoTemplate);

    /**
     * 修改视频模板
     *
     * @param videoTemplate 视频模板
     * @return 结果
     */
    int updateVideoTemplate(VideoTemplate videoTemplate);

    /**
     * 批量删除视频模板
     *
     * @param templateIds 需要删除的模板ID
     * @return 结果
     */
    int deleteVideoTemplateByIds(Long[] templateIds);

    /**
     * 删除视频模板信息
     *
     * @param templateId 模板ID
     * @return 结果
     */
    int deleteVideoTemplateById(Long templateId);
}
