package com.yunji.cup.entity.domain.resp.report;

import io.netty.buffer.ByteBuf;
import lombok.Getter;
import lombok.Setter;

/**
 * @author : peter-zhu
 * @date : 2025/2/15 13:44
 * @description : TODO
 **/
@Setter
@Getter
public class SysInfoReportResp extends ReportMsg{
    private int eventId; // 事件ID 4字节
    private byte rssi; // 信号
    private byte cargoDoorStatus; // 补货门状态
    private byte cargoTopStatus; // 补货仓顶部状态
    private byte cargoBottomStatus; // 补货仓底部状态
    private byte readSwitchStatus;  // 读数开关状态
    private byte dustProofDoorOpenStatus; // 防尘门开到位开关状态
    private byte dustProofDoorCloseStatus; // 防尘门关到位开关状态
    private byte shoppingDoorOpenStatus; // 购物门开到位开关状态
    private byte shoppingDoorCloseStatus; // 购物们关到位开关状态
    private byte trayInfraredStatus; // 托盘红外检测
    private byte antiPinchInfraredStatus; // 防夹手红外检测

    public SysInfoReportResp(ByteBuf byteBuf) {
        super(byteBuf);
    }

    @Override
    public void parseBody() {
        super.parseBody();
        ByteBuf bb = this.payload;
        this.setEventId(bb.readInt());
        this.setRssi(bb.readByte());
        this.setCargoDoorStatus(bb.readByte());
        this.setCargoTopStatus(bb.readByte());
        this.setCargoBottomStatus(bb.readByte());
        this.setReadSwitchStatus(bb.readByte());
        this.setDustProofDoorOpenStatus(bb.readByte());
        this.setDustProofDoorCloseStatus(bb.readByte());
        this.setShoppingDoorOpenStatus(bb.readByte());
        this.setShoppingDoorCloseStatus(bb.readByte());
        this.setTrayInfraredStatus(bb.readByte());
        this.setAntiPinchInfraredStatus(bb.readByte());
    }
}
