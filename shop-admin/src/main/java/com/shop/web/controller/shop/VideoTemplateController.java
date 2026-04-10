package com.shop.web.controller.shop;

import com.shop.common.annotation.Log;
import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.core.page.TableDataInfo;
import com.shop.common.enums.BusinessType;
import com.shop.common.utils.poi.ExcelUtil;
import com.shop.core.domain.shop.VideoTemplate;
import com.shop.core.service.shop.IVideoTemplateService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 视频模板Controller
 *
 * @author shop
 */
@RestController
@RequestMapping("/video/template")
public class VideoTemplateController extends BaseController {

    @Autowired
    private IVideoTemplateService videoTemplateService;

    /**
     * 查询视频模板列表
     */
    @PreAuthorize("@ss.hasPermi('video:template:list')")
    @GetMapping("/list")
    public TableDataInfo list(VideoTemplate videoTemplate) {
        startPage();
        List<VideoTemplate> list = videoTemplateService.selectVideoTemplateList(videoTemplate);
        return getDataTable(list);
    }

    /**
     * 导出视频模板列表
     */
    @PreAuthorize("@ss.hasPermi('video:template:export')")
    @Log(title = "视频模板", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, VideoTemplate videoTemplate) {
        List<VideoTemplate> list = videoTemplateService.selectVideoTemplateList(videoTemplate);
        ExcelUtil<VideoTemplate> util = new ExcelUtil<VideoTemplate>(VideoTemplate.class);
        util.exportExcel(response, list, "视频模板数据");
    }

    /**
     * 获取视频模板详细信息
     */
    @PreAuthorize("@ss.hasPermi('video:template:query')")
    @GetMapping(value = "/{templateId}")
    public AjaxResult getInfo(@PathVariable("templateId") Long templateId) {
        return success(videoTemplateService.selectVideoTemplateById(templateId));
    }

    /**
     * 新增视频模板
     */
    @PreAuthorize("@ss.hasPermi('video:template:add')")
    @Log(title = "视频模板", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody VideoTemplate videoTemplate) {
        return toAjax(videoTemplateService.insertVideoTemplate(videoTemplate));
    }

    /**
     * 修改视频模板
     */
    @PreAuthorize("@ss.hasPermi('video:template:edit')")
    @Log(title = "视频模板", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody VideoTemplate videoTemplate) {
        return toAjax(videoTemplateService.updateVideoTemplate(videoTemplate));
    }

    /**
     * 删除视频模板
     */
    @PreAuthorize("@ss.hasPermi('video:template:remove')")
    @Log(title = "视频模板", businessType = BusinessType.DELETE)
    @DeleteMapping("/{templateIds}")
    public AjaxResult remove(@PathVariable Long[] templateIds) {
        return toAjax(videoTemplateService.deleteVideoTemplateByIds(templateIds));
    }
}
