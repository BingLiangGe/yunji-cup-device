package com.yunji.cup.entity.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/1/24 15:24
 * @description : TODO
 **/
@Data
public class DeviceInfoDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private String imei;
    private Long eventId;
    //  是否关 1 关 0 开    状态 0 异常 1 是正常 检测 0-坏 1-好
    // 补货门开关
    private Integer refillDoorSwitch;
    // 防尘门开关
    private Integer dustProofDoorSwitch;
    // 落杯口开关
    private Integer cupDispenseSwitch;
    // 购物门开关
    private Integer shoppingDoorSwitch;
    // 托盘红外检测
    private Integer trayInfraredSensor;
    // 防夹手红外检测
    private Integer antiPinchInfraredSensor;
    // 补货门状态
    private Integer refillDoorStatus;
    // 防尘门状态
    private Integer dustProofDoorStatus;
    // 落杯口状态
    private Integer cupDispenseStatus;
    // 购物门状态
    private Integer shoppingDoorStatus;
    // 托盘红外状态
    private Integer trayInfraredStatus;
    // 防夹手红外状态
    private Integer antiPinchInfraredStatus;
    //最后上报时间
    private Date lastTime;

    private List<DevicePipeInfoDTO> pipeInfoList;

}
