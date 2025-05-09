package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.domain.DeviceException;
import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.domain.req.trans.OperateTransMsg;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.entity.enums.TransFirstLevelEnum;
import com.yunji.cup.entity.enums.TransSecondLevelEnum;

import static com.yunji.cup.entity.enums.DeviceErrorEnum.CHECKED_212510;

public class ShoppingStrategy implements ITransMsgStrategy{
    @Override
    public TransMsg strategyTranMsg(DropCupCommandDTO cmd) {
        OperateTransMsg rs = new OperateTransMsg();
        rs.setMessageType(TransFirstLevelEnum.SHOPPING.getCode());
        rs.setOrdinal((byte)1);
        boolean flag = true;
        switch (cmd.getDtoList().get(0).getNums()) {
            case 1:
                rs.setOperateType(TransSecondLevelEnum.SINGLE_PURCHASE_ONE_CUP.getCode());
                break;
            case 2:
                rs.setOperateType(TransSecondLevelEnum.SINGLE_PURCHASE_TWO_CUPS.getCode());
                break;
            case 3:
                rs.setOperateType(TransSecondLevelEnum.SINGLE_PURCHASE_THREE_CUPS.getCode());
                break;
            default:
                flag = false;
        }
        if (!flag)
            throw new DeviceException(CHECKED_212510, cmd.getDtoList().get(0).getNums());
        return rs;
    }
}
