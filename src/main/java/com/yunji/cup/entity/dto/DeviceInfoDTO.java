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
    //  0-异常  1-否   2-是
    private static final long serialVersionUID = 1L;
    private String imei;
    private Long eventId;
    private Integer rssi;  // 信号
    private Integer cargoDoorStatus;         // 补货门状态
    private Integer topInfraredStatus;       // 补货仓顶部红外状态
    private Integer bottomInfraredStatus;    // 补货仓底部红外状态
    private Integer readSwitchStatus;   // 读书开关状态
    private Integer dustProofDoorStatus;      // 防尘门状态
    private Integer shoppingDoorStatus;       // 购物门状态
    private Integer trayInfraredStatus;         // 托盘红外状态
    private Integer antiPinchInfraredStatus;    // 防夹手红外状态
    //最后上报时间
    private Date lastTime;

    private List<DevicePipeInfoDTO> pipeInfoList;

}
