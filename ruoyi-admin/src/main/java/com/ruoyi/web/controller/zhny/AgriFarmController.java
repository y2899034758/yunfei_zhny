package com.ruoyi.web.controller.zhny;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.yunfei.agrifarm.domain.AgriFarm;
import com.yunfei.agrifarm.service.IAgriFarmService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 农田信息Controller
 * 
 * @author ruoyi
 * @date 2026-01-08
 */
@RestController
@RequestMapping("/agrifarm/farm")
public class AgriFarmController extends BaseController
{
    @Autowired
    private IAgriFarmService agriFarmService;

    /**
     * 查询农田信息列表
     */
    @PreAuthorize("@ss.hasPermi('agrifarm:farm:list')")
    @GetMapping("/list")
    public TableDataInfo list(AgriFarm agriFarm)
    {
        startPage();
        List<AgriFarm> list = agriFarmService.selectAgriFarmList(agriFarm);
        return getDataTable(list);
    }

    /**
     * 导出农田信息列表
     */
    @PreAuthorize("@ss.hasPermi('agrifarm:farm:export')")
    @Log(title = "农田信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AgriFarm agriFarm)
    {
        List<AgriFarm> list = agriFarmService.selectAgriFarmList(agriFarm);
        ExcelUtil<AgriFarm> util = new ExcelUtil<AgriFarm>(AgriFarm.class);
        util.exportExcel(response, list, "农田信息数据");
    }

    /**
     * 获取农田信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('agrifarm:farm:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(agriFarmService.selectAgriFarmById(id));
    }

    /**
     * 新增农田信息
     */
    @PreAuthorize("@ss.hasPermi('agrifarm:farm:add')")
    @Log(title = "农田信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AgriFarm agriFarm)
    {
        return toAjax(agriFarmService.insertAgriFarm(agriFarm));
    }

    /**
     * 修改农田信息
     */
    @PreAuthorize("@ss.hasPermi('agrifarm:farm:edit')")
    @Log(title = "农田信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AgriFarm agriFarm)
    {
        return toAjax(agriFarmService.updateAgriFarm(agriFarm));
    }

    /**
     * 删除农田信息
     */
    @PreAuthorize("@ss.hasPermi('agrifarm:farm:remove')")
    @Log(title = "农田信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(agriFarmService.deleteAgriFarmByIds(ids));
    }
}
