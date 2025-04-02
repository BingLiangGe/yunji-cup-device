package com.yunji.cup.entity.dto;


import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class ExtendCommandDTO extends DropCupCommandDTO{

    private Integer quantity;

    public ExtendCommandDTO() {
    }

    public ExtendCommandDTO(String cmd, int eventId, String imei, Integer quantity) {
        super(cmd, eventId, imei);
        this.quantity = quantity;
    }
}
