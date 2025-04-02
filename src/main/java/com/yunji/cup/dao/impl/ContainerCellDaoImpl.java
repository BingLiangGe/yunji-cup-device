package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IContainerCellDao;
import com.yunji.cup.entity.po.ContainerCellPO;
import com.yunji.cup.mapper.IContainerCellMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ContainerCellDaoImpl extends MPJBaseServiceImpl<IContainerCellMapper, ContainerCellPO> implements IContainerCellDao {
    @Override
    public void updateCabinetCell(Integer ordinal, Long containerId, Integer topStatus, Integer bottomStatus) {
        lambdaUpdate().set(ContainerCellPO::getTopInfraredStatus,topStatus).set(ContainerCellPO::getBottomInfraredStatus,bottomStatus)
                .eq(ContainerCellPO::getOrdinal,ordinal).eq(ContainerCellPO::getContainerId,containerId).update();
    }
}
