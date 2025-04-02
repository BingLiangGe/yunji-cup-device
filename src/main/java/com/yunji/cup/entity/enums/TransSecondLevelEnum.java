package com.yunji.cup.entity.enums;

public enum TransSecondLevelEnum {
    // 门控制指令
    OPEN_RESTOCK_DOOR((byte)1,"打开补货门"),
    OPEN_DUSTPROOF_DOOR((byte)2,"打开防尘门"),
    CLOSE_DUSTPROOF_DOOR((byte)3,"关闭防尘门"),
    OPEN_SHOPPING_DOOR((byte)4,"打开购物门"),
    CLOSE_SHOPPING_DOOR ((byte)5,"关闭购物门"),

    // 购买操作指令
    SINGLE_PURCHASE_ONE_CUP((byte)6,"单次购买一杯"),
    SINGLE_PURCHASE_TWO_CUPS((byte)7,"单次购买两杯"),
    SINGLE_PURCHASE_THREE_CUPS((byte)8,"单次购买三杯"),
    ;

    private byte code;
    private String text;

    TransSecondLevelEnum(byte code, String text) {
        this.code = code;
        this.text = text;
    }

    public byte getCode() {
        return code;
    }

    public String getText() {
        return text;
    }
}
