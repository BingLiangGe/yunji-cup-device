package com.yunji.cup.service;

import com.yunji.cup.dao.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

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

    public void cabinetOnline(String imei) {

    }
}
