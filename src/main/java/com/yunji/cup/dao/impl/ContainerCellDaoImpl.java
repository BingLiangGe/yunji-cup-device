package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IContainerCellDao;
import com.yunji.cup.entity.po.ContainerCellPO;
import com.yunji.cup.mapper.IContainerCellMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ContainerCellDaoImpl extends MPJBaseServiceImpl<IContainerCellMapper, ContainerCellPO> implements IContainerCellDao {
}
