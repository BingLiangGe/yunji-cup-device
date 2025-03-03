package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.enums.TransStrategyEnum;

import java.util.HashMap;
import java.util.Map;

/**
 * @author : peter-zhu
 * @date : 2025/1/14 14:48
 * @description : TODO
 **/
public class TransMsgStrategyFactory {

    private static final Map<String, ITransMsgStrategy> strategies = new HashMap<>();


    static {
        strategies.put(TransStrategyEnum.PING.name(), new PingStrategy());
        strategies.put(TransStrategyEnum.GET_VERSION.name(), new GetVersionStrategy());
        strategies.put(TransStrategyEnum.DEVICE_GRADE.name(), new UpgradeStrategy());
    }

    public static ITransMsgStrategy getStrategy(String command) {
        return strategies.get(command);
    }
}
