package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.cup.entity.po.common.BaseDelPO;
import lombok.*;

import java.util.Date;

@TableName("t_container")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContainerPO extends BaseDelPO {

    @TableId(type = IdType.AUTO)
    private Long containerId;

    private String containerName;
    private String chipSn;
    private String chipImei;
    private String qrcode;
    private String version;
    private Integer onlineStatus;
    private Date onlineTime;
    private Date offlineTime;
    private Long typeId;
    private Long shapeId;
    private Date bindTime;
    private Integer battleLevel;
    private Integer battleStatus;
    private Date updateBattleTime;
    private Integer sleepStatus;
    private Integer rssi;  // 信号
    private Integer cargoDoorStatus;         // 补货门状态
    private Integer readSwitchStatus;   // 读书开关状态
    private Integer dustProofDoorStatus;      // 防尘门状态
    private Integer shoppingDoorStatus;       // 购物门状态
    private Integer trayInfraredStatus;         // 托盘红外状态
    private Integer antiPinchInfraredStatus;
}