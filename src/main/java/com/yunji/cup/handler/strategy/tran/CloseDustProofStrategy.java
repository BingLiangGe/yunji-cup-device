package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.domain.req.trans.OperateTransMsg;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.entity.enums.TransFirstLevelEnum;
import com.yunji.cup.entity.enums.TransSecondLevelEnum;

public class CloseDustProofStrategy implements ITransMsgStrategy{
    @Override
    public TransMsg strategyTranMsg(DropCupCommandDTO cmd) {
        OperateTransMsg msg = new OperateTransMsg();
        msg.setMessageType(TransFirstLevelEnum.ADD_CUP.getCode());
        msg.setOrdinal(cmd.getOrdinal());
        msg.setOperateType(TransSecondLevelEnum.CLOSE_DUSTPROOF_DOOR.getCode());
        return msg;
    }
}
