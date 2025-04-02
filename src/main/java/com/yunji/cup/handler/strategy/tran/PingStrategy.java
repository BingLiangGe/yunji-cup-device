package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.domain.req.trans.EmptyTransMsg;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.entity.enums.TransFirstLevelEnum;

/**
 * @author : peter-zhu
 * @date : 2025/1/24 14:23
 * @description : TODO
 **/
public class PingStrategy implements ITransMsgStrategy {
    @Override
    public TransMsg strategyTranMsg(DropCupCommandDTO cmd) {
        EmptyTransMsg getDeviceInfo = new EmptyTransMsg();
        getDeviceInfo.setEventId(-1);
        getDeviceInfo.setMessageType(TransFirstLevelEnum.PING.getCode());
        return getDeviceInfo;
    }
}
