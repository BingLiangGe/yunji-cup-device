package com.yunji.cup.service;

import com.yunji.cup.constant.DeviceCacheCode;
import com.yunji.cup.constant.DeviceLockCode;
import com.yunji.cup.dao.*;
import com.yunji.cup.entity.dto.DeviceInfoDTO;
import com.yunji.cup.entity.dto.UpGradeFileDTO;
import com.yunji.cup.entity.enums.OnlineStatus;
import com.yunji.cup.entity.po.ContainerCyclePO;
import com.yunji.cup.entity.po.ContainerPO;
import com.yunji.cup.entity.po.DeviceEventPO;
import com.yunji.cup.util.LockUtil;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2025/1/22 10:35
 * @description : TODO
 **/
@Service
@Slf4j
public class DeviceService {
    private final Logger logs = LoggerFactory.getLogger(this.getClass());

    @Resource
    private IContainerDao containerDao;
    @Resource
    private IContainerCellDao containerCellDao;
    @Resource
    private IContainerCycleDao containerCycleDao;
    @Resource
    private IDeviceEventDao deviceEventDao;
    @Resource
    private IUpgradeInfoDao upgradeInfoDao;
    @Resource
    private IUpgradeTaskDao upgradeTaskDao;


    public ContainerPO findByChipImei(String chip) {
        return containerDao.findByImei(chip);
    }

    @Transactional(rollbackFor = Exception.class)
    public void cabinetOnline(String imei) {
        containerDao.cabinetOnline(imei, new Date());
        handleCycle(imei, OnlineStatus.ONLINE.getCode());
    }

    @Transactional(rollbackFor = Exception.class)
    public void cabinetOffline(String imei) {
        containerDao.cabinetOffline(imei, new Date());
        handleCycle(imei, OnlineStatus.OFFLINE.getCode());
    }

    public void handleCycle(String imei, Integer status) {
        Date date = new Date();
//        String key = DeviceLockCode.DEVICE_CYCLE_LOCK + imei;
//        boolean getLock = LockUtil.tryLock(key, 3, 10, TimeUnit.SECONDS);
//        try {
//            if (getLock) {
                ContainerPO container = containerDao.findByImei(imei);
                if (container != null) {
                    ContainerCyclePO newestCycle = containerCycleDao.getNewestCycle(imei);
                    ContainerCyclePO cycle = new ContainerCyclePO();
                    cycle.setContainerId(container.getContainerId());
                    cycle.setCycleType(status);
                    cycle.setCreateTime(date);
                    cycle.setChipImei(imei);
                    cycle.setStartTime(date);
                    if (newestCycle != null) {
                        if (!status.equals(newestCycle.getCycleType())) {
                            containerCycleDao.modifyNewestCycle(date, newestCycle.getId());
                            containerCycleDao.save(cycle);
                        }
                    } else {
                        containerCycleDao.save(cycle);
                    }
                }
//            }
//        } finally {
//            LockUtil.unlock(key);
//        }
    }

    @Transactional
    public void updateCabinet(Long containerId, Integer cgStatus, Integer rsStatus, Integer dpStatus, Integer sdStatus, Integer tiStatus, Integer apStatus, Integer rssi) {
        containerDao.updateCabinet(containerId, cgStatus, rsStatus, dpStatus, sdStatus, tiStatus, apStatus,rssi);
    }

    @Transactional
    public void updateCabinetCell(Integer ordinal, Long containerId, Integer topStatus, Integer bottomStatus) {
        containerCellDao.updateCabinetCell(ordinal, containerId, topStatus, bottomStatus);
    }

//    public String selectVersion(String chipImei) {
//        return containerDao.selectVersion(chipImei);
//    }

    public void updateVersion(String imei, String version) {
        containerDao.updateVersion(imei, version);
    }

    public Date getUpdateTime(Long eventId) {
        return deviceEventDao.getUpdateTime(eventId);
    }

    @Transactional
    public void eventFinish(Long eventId) {
        deviceEventDao.eventFinish(eventId, new Date());
    }

    @Transactional
    public void updateEvent(Long eventId, String afterCmd) {
        deviceEventDao.updateEvent(eventId, afterCmd, new Date());
    }

    @Transactional(rollbackFor = Exception.class)
    public void finishTask(String imei) {
        UpGradeFileDTO upGradeFileData = DeviceFileCache.getInfo(imei);
        if (upGradeFileData != null) {
            Long infoId = upGradeFileData.getInfoId();
            upgradeInfoDao.finishTask(infoId);
            upgradeTaskDao.finishTask(infoId);
            SystemUtil.redisCache().delete(DeviceCacheCode.DEVICE_UPGRADE + imei);
            //删除升级任务
            SystemUtil.redisCache().delete(DeviceCacheCode.DEVICE_UPGRADE_TASK + imei);
            // 解锁任务key
            LockUtil.unLockWithoutThread(DeviceLockCode.CABINET_UPGRADE_LOCK + imei);
            // DeviceFileCache.removeInfo(imei);
        }
    }

    public void clearStrandedNum(Long containerId) {
        containerDao.clearStrandedNum(containerId);
    }

    public void addStrandedNum(Long containerId,Integer strandedNum,Long eventId) {
        containerDao.addStrandedNum(containerId,strandedNum,eventId);
    }

    public Integer getEventParamNum(Long eventId, String typeName) {
        return deviceEventDao.getEventParamNum(eventId,typeName);
    }
}
