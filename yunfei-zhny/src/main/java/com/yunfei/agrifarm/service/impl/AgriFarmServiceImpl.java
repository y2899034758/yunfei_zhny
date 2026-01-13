package com.yunfei.agrifarm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.yunfei.agrifarm.mapper.AgriFarmMapper;
import com.yunfei.agrifarm.domain.AgriFarm;
import com.yunfei.agrifarm.service.IAgriFarmService;

/**
 * 农田信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-08
 */
@Service
public class AgriFarmServiceImpl implements IAgriFarmService 
{
    @Autowired
    private AgriFarmMapper agriFarmMapper;

    /**
     * 查询农田信息
     * 
     * @param id 农田信息主键
     * @return 农田信息
     */
    @Override
    public AgriFarm selectAgriFarmById(Long id)
    {
        return agriFarmMapper.selectAgriFarmById(id);
    }

    /**
     * 查询农田信息列表
     * 
     * @param agriFarm 农田信息
     * @return 农田信息
     */
    @Override
    public List<AgriFarm> selectAgriFarmList(AgriFarm agriFarm)
    {
        return agriFarmMapper.selectAgriFarmList(agriFarm);
    }

    /**
     * 新增农田信息
     * 
     * @param agriFarm 农田信息
     * @return 结果
     */
    @Override
    public int insertAgriFarm(AgriFarm agriFarm)
    {
        agriFarm.setCreateTime(DateUtils.getNowDate());
        return agriFarmMapper.insertAgriFarm(agriFarm);
    }

    /**
     * 修改农田信息
     * 
     * @param agriFarm 农田信息
     * @return 结果
     */
    @Override
    public int updateAgriFarm(AgriFarm agriFarm)
    {
        agriFarm.setUpdateTime(DateUtils.getNowDate());
        return agriFarmMapper.updateAgriFarm(agriFarm);
    }

    /**
     * 批量删除农田信息
     * 
     * @param ids 需要删除的农田信息主键
     * @return 结果
     */
    @Override
    public int deleteAgriFarmByIds(Long[] ids)
    {
        return agriFarmMapper.deleteAgriFarmByIds(ids);
    }

    /**
     * 删除农田信息信息
     * 
     * @param id 农田信息主键
     * @return 结果
     */
    @Override
    public int deleteAgriFarmById(Long id)
    {
        return agriFarmMapper.deleteAgriFarmById(id);
    }
}
