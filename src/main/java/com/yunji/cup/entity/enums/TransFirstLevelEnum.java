package com.yunji.cup.entity.enums;

public enum TransFirstLevelEnum {

    ADD_CUP((byte)1,"加杯"),
    SHOPPING((byte)2,"购物"),
    PING((byte)3,"ping网络通断"),
    GET_VERSION((byte)4,"获取版本号"),
    OTA_UPDATE((byte)5,"ota升级"),
    ;

    private byte code;
    private String text;

    TransFirstLevelEnum(byte code, String text) {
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
