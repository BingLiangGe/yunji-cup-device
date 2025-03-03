package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.util.Date;

@TableName("tl_ct_container_cycle")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContainerCyclePO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long containerId;
    private String chipImei;
    private Date startTime;
    private Date endTime;
    private Integer cycleType;
    private Date createTime;
}