package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IContainerCycleDao;
import com.yunji.cup.entity.po.ContainerCyclePO;
import com.yunji.cup.mapper.IContainerCycleMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ContainerCycleDaoImpl extends MPJBaseServiceImpl<IContainerCycleMapper, ContainerCyclePO> implements IContainerCycleDao {
}
