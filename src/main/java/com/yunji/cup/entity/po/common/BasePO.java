package com.yunji.cup.entity.po.common;

import lombok.Data;

import java.time.Instant;

@Data
public class BasePO {

    private Long creator;
    private String createName;
    private Instant createTime;
    private Long updater;
    private String updateName;
    private Instant updateTime;
}
