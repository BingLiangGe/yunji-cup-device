package com.yunji.cup.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cup.entity.po.ContainerPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface IContainerMapper extends MPJBaseMapper<ContainerPO> {

    @Update("update t_container set stranded_num = stranded_num + #{strandedNum} where container_id = #{containerId} ")
    void addStrandedNum(@Param("containerId") Long containerId, @Param("strandedNum") Integer strandedNum);

    @Update("update t_container set stranded_num = 0 where container_id = #{containerId} ")
    void clearStrandedNum(Long containerId);
}
