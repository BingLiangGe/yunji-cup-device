package com.yunji.cup.handler.strategy.report;

import com.yunji.cup.entity.domain.resp.jt808.CommonResp;
import com.yunji.cup.entity.domain.resp.report.ReportMsg;
import com.yunji.cup.entity.domain.resp.report.SysInfoReportResp;
import com.yunji.cup.entity.dto.CupDeviceInfoDTO;
import com.yunji.cup.entity.dto.TransReportDTO;
import com.yunji.cup.entity.enums.DeviceEventEnum;
import com.yunji.cup.entity.po.ContainerPO;
import com.yunji.cup.handler.convert.DeviceConvert;
import com.yunji.cup.handler.strategy.jt808.AbsChannelReadHandler;
import com.yunji.cup.service.DeviceInfoCache;
import com.yunji.cup.util.JsonUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2025/2/15 11:49
 * @description : TODO
 **/
@Slf4j
@Service
public class SysInfoReport extends AbsTranReportMsg {

    private static final String STATUS_NORMAL = "正常";
    private static final String STATUS_ABNORMAL = "异常";
    private static final long EVENT_DIFF_TIME = 10 * 60 * 1000;
    private static final int SLEEP_HOURS = 2000;

    @Override
    public TransReportDTO handleReport(ChannelHandlerContext ctx, ReportMsg msg) {
        String imei = msg.getHeader().getImei();
        SysInfoReportResp sysInfo = (SysInfoReportResp) msg;
        log.info("ReportMsgHandler channelRead0 msg:{}", JsonUtil.toJsonString(msg));
        CupDeviceInfoDTO devInfo = DeviceConvert.convert(sysInfo);
        log.info("ReportMsgHandler channelRead0 info:{}", JsonUtil.toJsonString(devInfo));
        ContainerPO containerPO = deviceService.findByChipImei(imei);
        if (devInfo.getEventId() != null && devInfo.getEventId() > 0) {
            Date updateTime = deviceService.getUpdateTime(devInfo.getEventId());
            updateTime = updateTime == null ? new Date() : updateTime;
            long diffTime = System.currentTimeMillis() - updateTime.getTime();
            if (diffTime < EVENT_DIFF_TIME) {
                log.debug("ReportMsgHandler channelRead0 diffTime:{}", diffTime);
                // 拿到设备状态更新事件
                deviceService.updateEvent(devInfo.getEventId(), JsonUtil.toJsonString(devInfo));
                // 门全部关上 锁住 认为这个事件指令已经完成
                if (devInfo.getCargoDoorStatus() == 1 && devInfo.getDustProofDoorStatus() == 1 && devInfo.getShoppingDoorStatus() == 1) {
                    deviceService.eventFinish(devInfo.getEventId());
                }
                Integer orderNum = deviceService.getEventParamNum(devInfo.getEventId(), DeviceEventEnum.ORDER.name());
                log.debug("ReportMsgHandler channelRead0 infraredStatus{},eventId{}",devInfo.getTrayInfraredStatus(),devInfo.getEventId());
                if (devInfo.getTrayInfraredStatus().equals(1)) {
                    deviceService.clearStrandedNum(containerPO.getContainerId());}
                if (orderNum != null && devInfo.getTrayInfraredStatus().equals(2) && !devInfo.getEventId().equals(containerPO.getEventId())) {
                    deviceService.addStrandedNum(containerPO.getContainerId(), orderNum, devInfo.getEventId());
                }
            }
        }

        // 数据结果更新到缓存
        DeviceInfoCache.createInfo(devInfo);
        if (containerPO != null) {
            // 更新状态到格子表
            deviceService.updateCabinetCell(1, containerPO.getContainerId(), devInfo.getTopInfraredStatus(), devInfo.getBottomInfraredStatus());
            // 更新状态到售卖柜表
            deviceService.updateCabinet(containerPO.getContainerId(), devInfo.getCargoDoorStatus(), devInfo.getDustProofDoorStatus(), devInfo.getReadSwitchStatus(),
                    devInfo.getShoppingDoorStatus(), devInfo.getTrayInfraredStatus(), devInfo.getAntiPinchInfraredStatus(), devInfo.getRssi());

        }
        CommonResp resp = CommonResp.success(msg, AbsChannelReadHandler.getSerialNumber(ctx.channel()));
        log.info("ReportMsgHandler channelRead0 msg:{}", msg);
        return new TransReportDTO(true, true, resp);
    }

    @Override
    public ReportMsg getMsg(ByteBuf byteBuf) {
        return new SysInfoReportResp(byteBuf);
    }
}
