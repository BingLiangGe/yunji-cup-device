package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.cup.entity.po.common.BaseDelPO;
import lombok.*;

import java.time.Instant;

@TableName("t_container_cell")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContainerCellPO extends BaseDelPO {

    @TableId(type = IdType.AUTO)
    private Long cellId;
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
    private Integer distance;
    private Integer topInfraredStatus;
    private Integer bottomInfraredStatus;
    private Integer lockStatus;

}