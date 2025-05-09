package com.yunji.cup.handler.convert;

import com.yunji.cup.entity.domain.resp.report.SysInfoReportResp;
import com.yunji.cup.entity.dto.CupDeviceInfoDTO;
import com.yunji.cup.handler.validate.DeviceValidate;

import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2025/1/24 16:13
 * @description : TODO
 **/
public class DeviceConvert {

    public static CupDeviceInfoDTO convert(SysInfoReportResp msg) {
        CupDeviceInfoDTO devInfo = new CupDeviceInfoDTO();
        devInfo.setEventId((long) msg.getEventId());
        devInfo.setImei(msg.getHeader().getImei());
        devInfo.setRssi((int) msg.getRssi());
        devInfo.setCargoDoorStatus((int) msg.getCargoDoorStatus());
        devInfo.setTopInfraredStatus((int) msg.getCargoTopStatus());
        devInfo.setBottomInfraredStatus((int) msg.getCargoBottomStatus());
        devInfo.setReadSwitchStatus((int) msg.getReadSwitchStatus());
        devInfo.setDustProofDoorStatus(DeviceValidate.getDeviceStatus(msg.getDustProofDoorOpenStatus(), msg.getDustProofDoorCloseStatus()));
        devInfo.setShoppingDoorStatus(DeviceValidate.getDeviceStatus(msg.getShoppingDoorOpenStatus(), msg.getShoppingDoorCloseStatus()));
        devInfo.setTrayInfraredStatus((int)msg.getTrayInfraredStatus());
        devInfo.setAntiPinchInfraredStatus((int)msg.getAntiPinchInfraredStatus());
        devInfo.setLastTime(new Date());
        return devInfo;
    }
}
