package com.yunji.cup.dao;

import com.github.yulichang.base.MPJBaseService;
import com.yunji.cup.entity.dto.DeviceInfoDTO;
import com.yunji.cup.entity.po.DeviceEventPO;

import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2025/1/25 21:50
 * @description : TODO
 **/
public interface IDeviceEventDao extends MPJBaseService<DeviceEventPO> {

    void updateEvent(Long eventId, String afterCmd, Date date);

    void eventFinish(Long eventId, Date date);

    Date getUpdateTime(Long eventId);

    Integer getEventParamNum(Long eventId, String eventType);
}
