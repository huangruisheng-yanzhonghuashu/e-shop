package com.shop.web.controller.talent;

import com.shop.common.annotation.Log;
import com.shop.common.core.controller.BaseController;
import com.shop.common.core.domain.AjaxResult;
import com.shop.common.core.page.TableDataInfo;
import com.shop.common.enums.BusinessType;
import com.shop.common.utils.poi.ExcelUtil;
import com.shop.core.domain.talent.Talent;
import com.shop.core.service.ITalentService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;

/**
 * 达人信息Controller
 *
 * @author shop
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/talent/list")
public class TalentController extends BaseController {

    @Autowired
    private ITalentService talentService;

    /**
     * 查询达人信息列表
     */
    @PreAuthorize("@ss.hasPermi('talent:list:query')")
    @GetMapping("/list")
    public TableDataInfo list(Talent talent) {
        startPage();
        List<Talent> list = talentService.selectTalentList(talent);
        return getDataTable(list);
    }

    /**
     * 导出达人信息列表
     */
    @PreAuthorize("@ss.hasPermi('talent:list:export')")
    @Log(title = "达人信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Talent talent) {
        List<Talent> list = talentService.selectTalentList(talent);
        ExcelUtil<Talent> util = new ExcelUtil<Talent>(Talent.class);
        util.exportExcel(response, list, "达人信息数据");
    }

    /**
     * 获取达人信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('talent:list:query')")
    @GetMapping(value = "/{talentId}")
    public AjaxResult getInfo(@PathVariable("talentId") Long talentId) {
        return AjaxResult.success(talentService.selectTalentByTalentId(talentId));
    }

    /**
     * 新增达人信息
     */
    @PreAuthorize("@ss.hasPermi('talent:list:add')")
    @Log(title = "达人信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Talent talent) {
        String result = talentService.checkTalentUnique(talent);
        if (!"0".equals(result)) {
            return AjaxResult.error(result);
        }
        return toAjax(talentService.insertTalent(talent));
    }

    /**
     * 修改达人信息
     */
    @PreAuthorize("@ss.hasPermi('talent:list:edit')")
    @Log(title = "达人信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Talent talent) {
        String result = talentService.checkTalentUnique(talent);
        if (!"0".equals(result)) {
            return AjaxResult.error(result);
        }
        return toAjax(talentService.updateTalent(talent));
    }

    /**
     * 删除达人信息
     */
    @PreAuthorize("@ss.hasPermi('talent:list:remove')")
    @Log(title = "达人信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{talentIds}")
    public AjaxResult remove(@PathVariable Long[] talentIds) {
        return toAjax(talentService.deleteTalentByTalentIds(talentIds));
    }

    /**
     * 获取所有达人列表（用于下拉选择）
     */
    @PreAuthorize("@ss.hasPermi('talent:list:query')")
    @GetMapping("/all")
    public AjaxResult all() {
        Talent talent = new Talent();
        talent.setStatus("0");
        List<Talent> list = talentService.selectTalentList(talent);
        return AjaxResult.success(list);
    }
}
