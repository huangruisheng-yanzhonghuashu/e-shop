package com.shop.web.controller.shop;

import com.shop.common.annotation.Log;
import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.core.page.TableDataInfo;
import com.shop.common.enums.BusinessType;
import com.shop.common.utils.poi.ExcelUtil;
import com.shop.core.domain.shop.VideoGenerated;
import com.shop.core.service.shop.IVideoGeneratedService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 生成视频Controller
 *
 * @author shop
 */
@RestController
@RequestMapping("/video/generated")
public class VideoGeneratedController extends BaseController {

    @Autowired
    private IVideoGeneratedService videoGeneratedService;

    /**
     * 查询生成视频列表
     */
    @PreAuthorize("@ss.hasPermi('video:generated:list')")
    @GetMapping("/list")
    public TableDataInfo list(VideoGenerated videoGenerated) {
        startPage();
        List<VideoGenerated> list = videoGeneratedService.selectVideoGeneratedList(videoGenerated);
        return getDataTable(list);
    }

    /**
     * 导出生成视频列表
     */
    @PreAuthorize("@ss.hasPermi('video:generated:export')")
    @Log(title = "生成视频", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, VideoGenerated videoGenerated) {
        List<VideoGenerated> list = videoGeneratedService.selectVideoGeneratedList(videoGenerated);
        ExcelUtil<VideoGenerated> util = new ExcelUtil<VideoGenerated>(VideoGenerated.class);
        util.exportExcel(response, list, "生成视频数据");
    }

    /**
     * 获取生成视频详细信息
     */
    @PreAuthorize("@ss.hasPermi('video:generated:query')")
    @GetMapping(value = "/{videoId}")
    public AjaxResult getInfo(@PathVariable("videoId") Long videoId) {
        return success(videoGeneratedService.selectVideoGeneratedById(videoId));
    }

    /**
     * 新增生成视频
     */
    @PreAuthorize("@ss.hasPermi('video:generated:add')")
    @Log(title = "生成视频", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody VideoGenerated videoGenerated) {
        return toAjax(videoGeneratedService.insertVideoGenerated(videoGenerated));
    }

    /**
     * 修改生成视频
     */
    @PreAuthorize("@ss.hasPermi('video:generated:edit')")
    @Log(title = "生成视频", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody VideoGenerated videoGenerated) {
        return toAjax(videoGeneratedService.updateVideoGenerated(videoGenerated));
    }

    /**
     * 删除生成视频
     */
    @PreAuthorize("@ss.hasPermi('video:generated:remove')")
    @Log(title = "生成视频", businessType = BusinessType.DELETE)
    @DeleteMapping("/{videoIds}")
    public AjaxResult remove(@PathVariable Long[] videoIds) {
        return toAjax(videoGeneratedService.deleteVideoGeneratedByIds(videoIds));
    }
}
