package com.yunfei.agrifarm.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 农田信息对象 agri_farm
 * 
 * @author ruoyi
 * @date 2026-01-08
 */
public class AgriFarm extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 农田名称 */
    @Excel(name = "农田名称")
    private String name;

    /** 农田地理位置 */
    @Excel(name = "农田地理位置")
    private String location;

    /** 农田面积（亩） */
    @Excel(name = "农田面积", readConverterExp = "亩=")
    private BigDecimal area;

    /** 作物类型 */
    @Excel(name = "作物类型")
    private String cropType;

    /** 状态 0-禁用 1-启用 */
    @Excel(name = "状态 0-禁用 1-启用")
    private Integer status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getLocation() 
    {
        return location;
    }

    public void setArea(BigDecimal area) 
    {
        this.area = area;
    }

    public BigDecimal getArea() 
    {
        return area;
    }

    public void setCropType(String cropType) 
    {
        this.cropType = cropType;
    }

    public String getCropType() 
    {
        return cropType;
    }

    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("location", getLocation())
            .append("area", getArea())
            .append("cropType", getCropType())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("status", getStatus())
            .toString();
    }
}
