package com.yunji.cup.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cup.entity.po.DeviceEventPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Date;

@Mapper
public interface IDeviceEventMapper extends MPJBaseMapper<DeviceEventPO> {

    @Select("select update_time from tl_device_event where event_id = #{eventId} ")
    Date getUpdateTime(@Param("eventId") Long eventId);
}
