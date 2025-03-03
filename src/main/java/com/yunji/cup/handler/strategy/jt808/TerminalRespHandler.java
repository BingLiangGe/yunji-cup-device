package com.yunji.cup.handler.strategy.jt808;

import com.yunji.cup.constant.HandleConstant;
import com.yunji.cup.entity.domain.DataPacket;
import com.yunji.cup.entity.domain.resp.jt808.TerminalResp;
import com.yunji.cup.util.JsonUtil;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author : peter-zhu
 * @date : 2025/2/28 16:03
 * @description : TODO
 **/
@Slf4j
@Component(HandleConstant.TERMINAL_RESP_SERVICE)
@ChannelHandler.Sharable
public class TerminalRespHandler extends AbsChannelReadHandler<TerminalResp> {

    @Override
    protected void readData(ChannelHandlerContext channelHandlerContext, DataPacket dataPacket) {
        TerminalResp resp = (TerminalResp) dataPacket;
        log.info("TerminalRespHandler readData:{}", JsonUtil.toJsonString(resp));
    }
}
