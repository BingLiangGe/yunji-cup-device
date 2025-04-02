package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.cup.entity.po.common.BaseDelPO;
import lombok.*;

import java.time.Instant;

@TableName("tt_upgrade_task")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpgradeTaskPO extends BaseDelPO {
    
    private String taskCode;
    private String taskName;
    private Long fileId;
    private String chipType;
    private String version;
    private Integer taskStatus;
    private Instant startTime;
    private Instant closeTime;
    private Integer facilityNums;
    private Integer delFlag;
    private Long creator;
    private String createName;
    private Instant createTime;
    private Long updater;
    private String updateName;
    private Instant updateTime;
}