package com.yunfei.agrifarm.service;

import java.util.List;
import com.yunfei.agrifarm.domain.AgriFarm;

/**
 * 农田信息Service接口
 * 
 * @author ruoyi
 * @date 2026-01-08
 */
public interface IAgriFarmService 
{
    /**
     * 查询农田信息
     * 
     * @param id 农田信息主键
     * @return 农田信息
     */
    public AgriFarm selectAgriFarmById(Long id);

    /**
     * 查询农田信息列表
     * 
     * @param agriFarm 农田信息
     * @return 农田信息集合
     */
    public List<AgriFarm> selectAgriFarmList(AgriFarm agriFarm);

    /**
     * 新增农田信息
     * 
     * @param agriFarm 农田信息
     * @return 结果
     */
    public int insertAgriFarm(AgriFarm agriFarm);

    /**
     * 修改农田信息
     * 
     * @param agriFarm 农田信息
     * @return 结果
     */
    public int updateAgriFarm(AgriFarm agriFarm);

    /**
     * 批量删除农田信息
     * 
     * @param ids 需要删除的农田信息主键集合
     * @return 结果
     */
    public int deleteAgriFarmByIds(Long[] ids);

    /**
     * 删除农田信息信息
     * 
     * @param id 农田信息主键
     * @return 结果
     */
    public int deleteAgriFarmById(Long id);
}
