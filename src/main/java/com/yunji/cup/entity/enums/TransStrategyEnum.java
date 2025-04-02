package com.yunji.cup.entity.enums;

/**
 * @author : peter-zhu
 * @date : 2025/1/14 14:27
 * @description : TODO
 **/
public enum TransStrategyEnum {
    PING,//ping机器
    GET_DEVICE_INFO,// 获取设备信息
    GET_VERSION,//获取版本号
    DEVICE_GRADE,//升级
    OPEN_RESTOCK_DOOR, //打开补货门
    OPEN_SHOPPING_DOOR, //打开购物门
    CLOSE_SHOPPING_DOOR, //关闭购物门
    OPEN_DUSTPROOF_DOOR,//打开防尘门
    CLOSE_DUSTPROOF_DOOR, //关闭防尘门
    SHOPPING,//购物
    ;
}
