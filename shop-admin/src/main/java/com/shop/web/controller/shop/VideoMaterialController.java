package com.shop.web.controller.shop;

import com.shop.common.annotation.Log;
import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.core.page.TableDataInfo;
import com.shop.common.enums.BusinessType;
import com.shop.common.utils.poi.ExcelUtil;
import com.shop.core.domain.shop.VideoMaterial;
import com.shop.core.service.shop.IVideoMaterialService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 视频素材Controller
 *
 * @author shop
 */
@RestController
@RequestMapping("/video/material")
public class VideoMaterialController extends BaseController {

    @Autowired
    private IVideoMaterialService videoMaterialService;

    /**
     * 查询视频素材列表
     */
    @PreAuthorize("@ss.hasPermi('video:material:list')")
    @GetMapping("/list")
    public TableDataInfo list(VideoMaterial videoMaterial) {
        startPage();
        List<VideoMaterial> list = videoMaterialService.selectVideoMaterialList(videoMaterial);
        return getDataTable(list);
    }

    /**
     * 导出视频素材列表
     */
    @PreAuthorize("@ss.hasPermi('video:material:export')")
    @Log(title = "视频素材", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, VideoMaterial videoMaterial) {
        List<VideoMaterial> list = videoMaterialService.selectVideoMaterialList(videoMaterial);
        ExcelUtil<VideoMaterial> util = new ExcelUtil<VideoMaterial>(VideoMaterial.class);
        util.exportExcel(response, list, "视频素材数据");
    }

    /**
     * 获取视频素材详细信息
     */
    @PreAuthorize("@ss.hasPermi('video:material:query')")
    @GetMapping(value = "/{materialId}")
    public AjaxResult getInfo(@PathVariable("materialId") Long materialId) {
        return success(videoMaterialService.selectVideoMaterialById(materialId));
    }

    /**
     * 新增视频素材
     */
    @PreAuthorize("@ss.hasPermi('video:material:add')")
    @Log(title = "视频素材", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody VideoMaterial videoMaterial) {
        return toAjax(videoMaterialService.insertVideoMaterial(videoMaterial));
    }

    /**
     * 修改视频素材
     */
    @PreAuthorize("@ss.hasPermi('video:material:edit')")
    @Log(title = "视频素材", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody VideoMaterial videoMaterial) {
        return toAjax(videoMaterialService.updateVideoMaterial(videoMaterial));
    }

    /**
     * 删除视频素材
     */
    @PreAuthorize("@ss.hasPermi('video:material:remove')")
    @Log(title = "视频素材", businessType = BusinessType.DELETE)
    @DeleteMapping("/{materialIds}")
    public AjaxResult remove(@PathVariable Long[] materialIds) {
        return toAjax(videoMaterialService.deleteVideoMaterialByIds(materialIds));
    }
}
