package com.yunji.cup.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cup.entity.po.ContainerCyclePO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface IContainerCycleMapper extends MPJBaseMapper<ContainerCyclePO> {
    @Select("SELECT max(id) FROM ContainerCyclePO WHERE chipImei =#{imei} and cycleType =#{code}")
    Long getNewestCycleId(String imei, Integer code);
}
