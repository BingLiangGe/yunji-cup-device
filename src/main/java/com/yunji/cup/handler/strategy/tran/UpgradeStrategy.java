package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.domain.req.trans.OtaTransMsg;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.entity.enums.TransFirstLevelEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author : peter-zhu
 * @date : 2025/2/12 15:03
 * @description : TODO
 **/
public class UpgradeStrategy implements ITransMsgStrategy {


    private static final Logger log = LoggerFactory.getLogger(UpgradeStrategy.class);

    @Override
    public TransMsg strategyTranMsg(DropCupCommandDTO writeData) {
        OtaTransMsg rs = new OtaTransMsg();
        rs.setEventId(-1);
        rs.setMessageType(TransFirstLevelEnum.OTA_UPDATE.getCode());
        return rs;
    }
}
