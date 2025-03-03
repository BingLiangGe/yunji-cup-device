package com.yunji.cup.entity.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author : peter-zhu
 * @date : 2025/1/10 11:01
 * @description : TODO
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class DropCupHandleDTO extends DropCupCommandDTO {
    private String serviceHandle;
}
