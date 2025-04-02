package com.yunji.cup.entity.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author : peter-zhu
 * @date : 2025/2/17 15:36
 * @description : TODO
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class UpgradeCommandDTO  extends DropCupCommandDTO  {
    private String filePath;

    public UpgradeCommandDTO(String cmd, String imei, int eventId,  String filePath) {
        super(cmd, eventId, imei);
        this.filePath = filePath;
    }

    public UpgradeCommandDTO() {
    }
}
