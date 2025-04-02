package com.yunji.cup.handler.strategy.report;

import com.yunji.cup.entity.domain.resp.report.ReportMsg;
import com.yunji.cup.entity.domain.resp.report.UpgradeResp;
import com.yunji.cup.entity.dto.TransReportDTO;
import com.yunji.cup.service.DeviceService;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author : peter-zhu
 * @date : 2025/2/13 13:51
 * @description : TODO
 **/
@Service
@Slf4j
public class OtaReport extends AbsTranReportMsg {

    @Resource
    private DeviceService deviceService;

    @Override
    public TransReportDTO handleReport(ChannelHandlerContext ctx, ReportMsg msg) {
        UpgradeResp resp = (UpgradeResp) msg;
        deviceService.finishTask(msg.getHeader().getImei());
        return null;
    }

    @Override
    public ReportMsg getMsg(ByteBuf byteBuf) {
        return new UpgradeResp(byteBuf);
    }
}

