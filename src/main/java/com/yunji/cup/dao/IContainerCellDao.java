package com.yunji.cup.dao;

import com.github.yulichang.base.MPJBaseService;
import com.yunji.cup.entity.po.ContainerCellPO;

/**
 * @author : peter-zhu
 * @date : 2025/1/23 11:16
 * @description : TODO
 **/
public interface IContainerCellDao extends MPJBaseService<ContainerCellPO> {

    void updateCabinetCell(Integer ordinal, Long containerId, Integer topStatus, Integer bottomStatus);
}
