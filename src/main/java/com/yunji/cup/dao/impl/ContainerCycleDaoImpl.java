package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IContainerCycleDao;
import com.yunji.cup.entity.po.ContainerCyclePO;
import com.yunji.cup.entity.po.ContainerPO;
import com.yunji.cup.mapper.IContainerCycleMapper;
import org.springframework.stereotype.Repository;

import java.util.Date;

/**
 * @author Mayn
 */
@Repository
public class ContainerCycleDaoImpl extends MPJBaseServiceImpl<IContainerCycleMapper, ContainerCyclePO> implements IContainerCycleDao {
    @Override
    public void modifyNewestCycle(Date date, Long newestCycleId) {
        lambdaUpdate().set(ContainerCyclePO::getEndTime,date).eq(ContainerCyclePO::getId,newestCycleId).update();
    }

    @Override
    public ContainerCyclePO getNewestCycle(String imei ) {
        return baseMapper.getNewestCycleId(imei);
    }
}
