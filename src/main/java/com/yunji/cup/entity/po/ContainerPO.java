package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.util.Date;

@TableName("t_container")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContainerPO {

    @TableId(type = IdType.AUTO)
    private Long id;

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
    private Integer delFlag;
    private Long creator;
    private String createName;
    private Date createTime;
    private Long updater;
    private String updateName;
    private Date updateTime;
    private Integer battleLevel;
    private Integer battleStatus;
    private Date updateBattleTime;
    private Integer sleepStatus;
}