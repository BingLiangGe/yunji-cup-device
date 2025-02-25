package com.yunji.hygiene.handler.strategy.jt808;

import com.yunji.hygiene.config.ChannelManager;
import com.yunji.hygiene.constant.HandleConstant;
import com.yunji.hygiene.entity.domain.DataPacket;
import com.yunji.hygiene.entity.domain.req.jt808.RegisterMsg;
import com.yunji.hygiene.entity.domain.resp.jt808.RegisterResp;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * @Author: peter
 * @Date: 2025-01-16
 * @Description: 注册消息->RegisterResp
 * @Version: 1.0
 */

@Slf4j
@Component(HandleConstant.REGISTER_SERVICE)
@ChannelHandler.Sharable
public class RegisterMsgHandler extends AbsChannelReadHandler<RegisterMsg> {

    @Override
    protected void readData(ChannelHandlerContext ctx, DataPacket msg){
        log.debug(msg.toString());
        String imei = ChannelManager.getImei(ctx.channel());
        deviceService.cabinetOnline(imei, new Date());
        //默认鉴权成功
        RegisterResp resp = RegisterResp.success(msg, getSerialNumber(ctx.channel()));
        write(ctx, resp);
    }
}
