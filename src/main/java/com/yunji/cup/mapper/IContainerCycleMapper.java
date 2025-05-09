package com.yunji.cup.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cup.entity.po.ContainerCyclePO;
import com.yunji.cup.entity.po.ContainerPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface IContainerCycleMapper extends MPJBaseMapper<ContainerCyclePO> {
    @Select("SELECT * FROM ContainerCyclePO WHERE id=(SELECT max(id) FROM ContainerCyclePO WHERE chipImei =#{imei})")
    ContainerCyclePO getNewestCycleId(String imei);
}
