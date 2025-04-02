package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.domain.req.trans.OperateTransMsg;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.entity.enums.TransFirstLevelEnum;
import com.yunji.cup.entity.enums.TransSecondLevelEnum;


/**
 * @author : peter-zhu
 * @date : 2025/1/14 14:51
 * @description : TODO
 **/
public class OpenShoppingStrategy implements ITransMsgStrategy {
    @Override
    public TransMsg strategyTranMsg(DropCupCommandDTO cmd) {
        OperateTransMsg rs = new OperateTransMsg();
        rs.setMessageType(TransFirstLevelEnum.ADD_CUP.getCode());
        rs.setOrdinal(cmd.getOrdinal());
        rs.setOperateType(TransSecondLevelEnum.OPEN_SHOPPING_DOOR.getCode());
        return rs;
    }
}
