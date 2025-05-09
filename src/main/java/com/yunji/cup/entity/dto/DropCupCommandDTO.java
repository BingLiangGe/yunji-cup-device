package com.yunji.cup.entity.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2024/12/30 09:30
 * @description : TODO
 **/
@Data
public class DropCupCommandDTO {
    @NotNull(message = "指令不能为空")
    private String cmd;
    @NotBlank(message = "imei不能为空")
    private String imei;
    int eventId;
    private List<DeviceShoppingDTO> dtoList;

    public DropCupCommandDTO() {
    }

    public DropCupCommandDTO(String cmd, int eventId, String imei) {
        this.cmd = cmd;
        this.imei = imei;
        this.eventId = eventId;
    }
}
