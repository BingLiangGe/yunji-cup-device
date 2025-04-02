package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.domain.req.trans.EmptyTransMsg;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.entity.enums.TransFirstLevelEnum;

/**
 * @author : peter-zhu
 * @date : 2025/2/10 14:56
 * @description : TODO
 **/
public class GetVersionStrategy implements ITransMsgStrategy {
    @Override
    public TransMsg strategyTranMsg(DropCupCommandDTO cmd) {
        EmptyTransMsg getDeviceInfo = new EmptyTransMsg();
        getDeviceInfo.setEventId(-1);
        getDeviceInfo.setMessageType(TransFirstLevelEnum.GET_VERSION.getCode());
        return getDeviceInfo;
    }
}
