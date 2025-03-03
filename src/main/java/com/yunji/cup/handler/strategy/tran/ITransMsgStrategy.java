package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.service.DeviceService;
import com.yunji.cup.util.SpringUtils;

/**
 * @author : peter-zhu
 * @date : 2025/1/14 14:25
 * @description : TODO
 **/
public interface ITransMsgStrategy {
    TransMsg strategyTranMsg(DropCupCommandDTO cmd);

    default DeviceService deviceService(){
        return SpringUtils.getBean(DeviceService.class);
    }
}
