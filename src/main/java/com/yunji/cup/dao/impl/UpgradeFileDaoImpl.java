package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IUpgradeFileDao;
import com.yunji.cup.entity.po.UpgradeFilePO;
import com.yunji.cup.mapper.IUpgradeFileMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UpgradeFileDaoImpl extends MPJBaseServiceImpl<IUpgradeFileMapper, UpgradeFilePO> implements IUpgradeFileDao {
    @Override
    public void finishTask(Long infoId) {

    }
}
