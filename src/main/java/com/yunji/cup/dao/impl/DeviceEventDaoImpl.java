package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IDeviceEventDao;
import com.yunji.cup.entity.po.DeviceEventPO;
import com.yunji.cup.mapper.IDeviceEventMapper;
import org.springframework.stereotype.Repository;

@Repository
public class DeviceEventDaoImpl extends MPJBaseServiceImpl<IDeviceEventMapper, DeviceEventPO> implements IDeviceEventDao {
}
