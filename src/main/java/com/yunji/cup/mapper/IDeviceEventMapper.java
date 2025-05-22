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

    @Select("SELECT SUM(jt.nums) AS total_nums FROM tl_device_event " +
            "JOIN JSON_TABLE(  event_param, " +
            "    '$.dtoList[*]' COLUMNS (nums INT PATH '$.nums') ) AS jt " +
            "WHERE event_id = #{eventId} AND event_type =#{eventType} ")
    Integer getEventParamNum(@Param("eventId") Long eventId,@Param("eventType") String eventType);
}
