package com.yunji.cup.dao;

import com.github.yulichang.base.MPJBaseService;
import com.yunji.cup.entity.po.ContainerCyclePO;
import com.yunji.cup.entity.po.ContainerPO;

import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2025/1/23 11:20
 * @description : TODO
 **/
public interface IContainerCycleDao extends MPJBaseService<ContainerCyclePO> {

    void modifyNewestCycle(Date date, Long newestCycleId);

    ContainerCyclePO getNewestCycle(String imei);
}
