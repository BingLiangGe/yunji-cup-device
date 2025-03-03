package com.yunji.cup.entity.enums;

import lombok.Getter;

/**
 * @author : peter-zhu
 * @date : 2025/1/11 11:22
 * @description : TODO
 **/
@Getter
public enum TransEnum {
    HAND_SHARK("HAND_SHARK", (byte) 1, "????"),//保留不用
    PING("PING", (byte) 3, "ping机器"),
    GET_VERSION("GET_VERSION", (byte) 4, "获取版本号"),
    IR_DISTANCE("IR_DISTANCE", (byte) 6, "????"),//保留不用
    SYS_INFO("SYS_INFO", (byte) 7, "状态上报"),
    OTA_READY("OTA", (byte) 10, "ota"),
    ;

    TransEnum(String cmd, byte issueType, String description) {
        this.cmd = cmd;
        this.issueType = issueType;
        this.description = description;
    }

    public static String getCmdByType(byte messageType) {
        for (TransEnum issueEnum : TransEnum.values()) {
            if (issueEnum.getIssueType() == messageType) {
                return issueEnum.getCmd();
            }
        }
        return null;
    }

    public static TransEnum getIssueEnumByCmd(String cmd) {
        for (TransEnum issueEnum : TransEnum.values()) {
            if (issueEnum.cmd.equals(cmd)) {
                return issueEnum;
            }
        }
        return null;
    }

    private final String cmd;
    // 下发类型
    private final byte issueType;
    private final String description;
}
