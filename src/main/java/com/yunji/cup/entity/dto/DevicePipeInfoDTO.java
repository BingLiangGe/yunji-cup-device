package com.yunji.cup.entity.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author Mayn
 */
@Data
public class DevicePipeInfoDTO implements Serializable {
    // 补货仓顶部红外检测
    private Integer topInfraredSensor;
    // 补货仓底部红外检测
    private Integer bottomInfraredSensor;
    // 补货仓顶部红外状态
    private Integer topInfraredStatus;
    // 补货仓底部红外状态
    private Integer bottomInfraredStatus;
}
