package com.yunji.cup.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cup.entity.po.ContainerCyclePO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface IContainerCycleMapper extends MPJBaseMapper<ContainerCyclePO> {
    @Select("SELECT * FROM tl_ct_container_cycle WHERE id=(SELECT max(id) FROM tl_ct_container_cycle WHERE chip_imei =#{imei})")
    ContainerCyclePO getNewestCycleId(String imei);
}
