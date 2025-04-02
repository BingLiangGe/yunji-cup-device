package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IUpgradeTaskDao;
import com.yunji.cup.entity.po.UpgradeTaskPO;
import com.yunji.cup.mapper.IUpgradeTaskMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UpgradeTaskDaoImpl extends MPJBaseServiceImpl<IUpgradeTaskMapper, UpgradeTaskPO> implements IUpgradeTaskDao {

    @Override
    public void finishTask(Long infoId) {
        baseMapper.finishTask(infoId);
    }
}
