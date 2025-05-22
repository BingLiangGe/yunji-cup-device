package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IDeviceEventDao;
import com.yunji.cup.entity.dto.DeviceInfoDTO;
import com.yunji.cup.entity.po.DeviceEventPO;
import com.yunji.cup.mapper.IDeviceEventMapper;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public class DeviceEventDaoImpl extends MPJBaseServiceImpl<IDeviceEventMapper, DeviceEventPO> implements IDeviceEventDao {
    @Override
    public void updateEvent(Long eventId, String afterCmd, Date date) {
        lambdaUpdate().set(DeviceEventPO::getAfterCmd, afterCmd).set(DeviceEventPO::getUpdateTime, date).eq(DeviceEventPO::getEventId, eventId).update();
    }

    @Override
    public void eventFinish(Long eventId, Date date) {
        lambdaUpdate().set(DeviceEventPO::getFinishStatus, 1).set(DeviceEventPO::getUpdateTime, date).eq(DeviceEventPO::getEventId, eventId).update();
    }

    @Override
    public Date getUpdateTime(Long eventId) {
        return  baseMapper.getUpdateTime(eventId);
    }

    @Override
    public Integer getEventParamNum(Long eventId, String eventType) {
        return baseMapper.getEventParamNum(eventId,eventType);
    }

}
