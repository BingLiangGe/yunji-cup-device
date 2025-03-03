package com.yunji.cup.handler.strategy.report;

import com.yunji.cup.entity.domain.resp.report.ReportMsg;
import com.yunji.cup.entity.dto.TransReportDTO;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/**
 * @author : peter-zhu
 * @date : 2025/2/13 13:53
 * @description : TODO
 **/
public interface ITranReportMsg {
    int PACKET_SIZE = 256;

    TransReportDTO handleReport(ChannelHandlerContext ctx, ReportMsg msg);

    ReportMsg getMsg(ByteBuf byteBuf);
}
