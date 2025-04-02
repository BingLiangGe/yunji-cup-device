package com.yunji.cup.dao;

import com.github.yulichang.base.MPJBaseService;
import com.yunji.cup.entity.po.ContainerCyclePO;

import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2025/1/23 11:20
 * @description : TODO
 **/
public interface IContainerCycleDao extends MPJBaseService<ContainerCyclePO> {

    void modifyNewestCycle(Date date, Long newestCycleId);

    Long getNewestCycleId(String imei, Integer code);
}
