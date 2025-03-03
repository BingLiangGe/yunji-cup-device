package com.yunji.cup.service;

import com.yunji.cup.constant.DeviceLockCode;
import com.yunji.cup.dao.*;
import com.yunji.cup.util.LockUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * @author : peter-zhu
 * @date : 2025/1/22 10:35
 * @description : TODO
 **/
@Service
public class DeviceService {
    private final Logger logs = LoggerFactory.getLogger(this.getClass());

    private IContainerCellDao containerCellDao;
    private IContainerCycleDao containerCycleDao;
    private IContainerDao containerDao;
    private IDeviceEventDao deviceEventDao;
    private IUpgradeFileDao upgradeFileDao;
    private IUpgradeInfoDao upgradeInfoDao;
    private IUpgradeTaskDao upgradeTaskDao;

    @Transactional(rollbackFor = Exception.class)
    public void cabinetOnline(String imei) {
        //containerRep.cabinetOnline(imei, new Date());
        handleCycle(imei, true);
    }

    @Transactional(rollbackFor = Exception.class)
    public void cabinetOffline(String imei) {
        //containerRep.cabinetOffline(imei, new Date());
        handleCycle(imei, false);
    }

    public void handleCycle(String imei, boolean online) {
        Date date = new Date();
        String key = DeviceLockCode.DEVICE_CYCLE_LOCK + imei;
        boolean getLock = LockUtil.tryLock(key, 3, 10, TimeUnit.SECONDS);
        try {
//            if (getLock) {
//                ContainerPO container = containerRep.findByChipImeiAndDelFlag(imei, 0);
//                if (container != null) {
//                    ContainerCyclePO cycle = new ContainerCyclePO();
//                    cycle.setContainerId(container.getId());
//                    cycle.setCreateTime(date);
//                    cycle.setChipImei(imei);
//                    cycle.setStartTime(date);
//                    if (online) {
//                        cycle.setCycleType(OnlineStatus.ONLINE.getCode());
//                        Long newestCycleId = cycleRep.getNewestCycleId(imei, OnlineStatus.OFFLINE.getCode());
//                        cycleRep.modifyNewestCycle(date, newestCycleId);
//                    } else {
//                        cycle.setCycleType(OnlineStatus.OFFLINE.getCode());
//                        Long newestCycleId = cycleRep.getNewestCycleId(imei, OnlineStatus.ONLINE.getCode());
//                        cycleRep.modifyNewestCycle(date, newestCycleId);
//                    }
//                    cycleRep.save(cycle);
//                }
//            }
        } finally {
            LockUtil.unlock(key);
        }
    }
}
