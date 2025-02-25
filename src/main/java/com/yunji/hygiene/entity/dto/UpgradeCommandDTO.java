package com.yunji.hygiene.entity.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author : peter-zhu
 * @date : 2025/2/17 15:36
 * @description : TODO
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class UpgradeCommandDTO extends HygieneCommandDTO {
    private Long fileId;
    private Long infoId;
}
