package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IUpgradeInfoDao;
import com.yunji.cup.entity.po.UpgradeInfoPO;
import com.yunji.cup.mapper.IUpgradeInfoMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UpgradeInfoDaoImpl extends MPJBaseServiceImpl<IUpgradeInfoMapper, UpgradeInfoPO> implements IUpgradeInfoDao {
}
