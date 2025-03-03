package com.yunji.cup.dao.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IContainerDao;
import com.yunji.cup.entity.po.ContainerPO;
import com.yunji.cup.mapper.IContainerMapper;
import org.springframework.stereotype.Repository;


@Repository
public class ContainerDaoImpl extends MPJBaseServiceImpl<IContainerMapper, ContainerPO> implements IContainerDao {

    @Override
    public Integer cabinetOnline(Integer onlineStatus,String chip) {
        return null;
    }
}
