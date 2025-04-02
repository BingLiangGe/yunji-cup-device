package com.yunji.cup.handler.validate;

public class DeviceValidate {

    public static Integer getDeviceStatus(byte status1 ,byte status2){
        return status1 == (byte) 2 && status2 == (byte) 1 ? 2 :
                status1 == (byte) 1 && status2 == (byte) 2 ? 1 : 0;
    }

}
