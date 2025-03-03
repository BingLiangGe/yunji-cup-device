package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.Instant;

@TableName("t_container_cell")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContainerCellPO {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private Long containerId;
    private Integer ordinal;
    private Integer productId;
    private String productName;
    private Integer status;
    private Instant statusUpdateTime;
    private Integer productQuantity;
    private Integer lackStatus;
    private Instant lackTime;
    private Integer ceilingQuantity;
    private Integer sendStatus;
    private Integer delFlag;
    private Long creator;
    private String createName;
    private Instant createTime;
    private Long updater;
    private String updateName;
    private Instant updateTime;
    private Integer distance;
    private Integer inLimitStatus;
    private Integer outLimitStatus;
    private Integer lockStatus;

}