package com.yunji.cup.handler.strategy.jt808;

import com.yunji.cup.codec.JT808Decoder;
import com.yunji.cup.constant.HandleConstant;
import com.yunji.cup.entity.domain.DataPacket;
import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.domain.resp.report.ReportMsg;
import com.yunji.cup.entity.dto.TransReportDTO;
import com.yunji.cup.handler.strategy.report.ITranReportMsg;
import com.yunji.cup.handler.strategy.report.TransReportFactory;
import com.yunji.cup.util.JsonUtil;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @Author: peter
 * @Date: 2025-01-16
 * @Description: 注册消息->RegisterResp
 * @Version: 1.0
 */

@Slf4j
@Component(HandleConstant.REPORT_SERVICE)
@ChannelHandler.Sharable
public class ReportMsgHandler extends AbsChannelReadHandler<ReportMsg> {
    @Override
    protected void readData(ChannelHandlerContext ctx, DataPacket msg) {
        ReportMsg reportMsg = (ReportMsg) msg;
        log.debug("ReportMsgHandler readData reportMsg:{}", JsonUtil.toJsonString(reportMsg));
        ITranReportMsg strategy = TransReportFactory.getStrategy(reportMsg.getMessageType());
        TransReportDTO transAckDTO = strategy.handleReport(ctx, reportMsg);
        if (transAckDTO != null && transAckDTO.isSuccess() && transAckDTO.isTrans()) {
            log.debug("ReportMsgHandler readData transAckDTO:{}", transAckDTO);
            if (transAckDTO.getDataPacket() instanceof TransMsg) {
                log.debug("ReportMsgHandler  instanceof TransMsg true");
                TransMsg transMsg = (TransMsg) transAckDTO.getDataPacket();
                DataPacket packet = convertTransMsg(-1, ctx.channel(),
                        msg.getHeader().getImei(), transMsg);
                //JT808Decoder.printByteBuff(packet.getPayload());
                log.debug("ReportMsgHandler readData and write packet:{}", JsonUtil.toJsonString(packet));
                ctx.channel().writeAndFlush(packet);
            } else
                ctx.channel().writeAndFlush(transAckDTO.getDataPacket());
        }
    }
}
