package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.Instant;

@TableName("tb_upgrade_info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpgradeInfoPO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String taskCode;
    private Long containerId;
    private String containerName;
    private String chipImei;
    private Integer typeId;
    private String typeName;
    private Integer onlineStatus;
    private Long fileId;
    private String chipType;
    private String version;
    private Integer infoStatus;
    private Integer whetherRetry;
    private Integer retryTimes;
    private Instant startTime;
    private Instant closeTime;
    private Instant useTime;
    private Integer delFlag;
    private Long creator;
    private String createName;
    private Instant createTime;
    private Long updater;
    private String updateName;
    private Instant updateTime;
}