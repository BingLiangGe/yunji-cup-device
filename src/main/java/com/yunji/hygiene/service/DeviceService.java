package com.yunji.hygiene.service;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.yunji.hygiene.constant.DeviceLockCode;
import com.yunji.hygiene.entity.enums.OnlineStatus;
import com.yunji.hygiene.entity.po.ContainerCyclePO;
import com.yunji.hygiene.entity.po.ContainerPO;
import com.yunji.hygiene.entity.po.UpgradeFilePO;
import com.yunji.hygiene.repository.*;
import com.yunji.hygiene.util.JsonUtil;
import com.yunji.hygiene.util.LockUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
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

    @Resource
    private IContainerRepository containerRep;
    @Resource
    private IContainerCycleRepository cycleRep;
    @Resource
    private IContainerCellRepository cellRepo;
    @Resource
    private IDeviceEventRepository eventRepo;
    @Resource
    private IUpgradeFileRepository upgradeFileRepo;
    @Resource
    private IUpgradeTaskRepo upgradeTaskRepo;
    @Resource
    private IUpgradeInfoRepo upgradeInfoRepo;

//    public Long findIdByChipImei(String chip) {
//        return containerRep.findIdByChipImeiAndDelFlag(chip, 0);
//    }

    public ContainerPO findByChipImei(String chip) {
        return containerRep.findByChipImeiAndDelFlag(chip, 0);
    }

    @Transactional(rollbackFor = Exception.class)
    public void cabinetOnline(String chip, Date time) {
        boolean b = addCycle(chip, time, OnlineStatus.ONLINE.getCode());
        logs.debug("ICabinetService cabinetOnline:{},rs:{}", chip, b);
    }

    @Transactional(rollbackFor = Exception.class)
    public void cabinetOffline(String chip, Date time) {
        boolean b = addCycle(chip, time, OnlineStatus.OFFLINE.getCode());
        logs.debug("ICabinetService cabinetOffline:{},rs:{}", chip, b);
    }

    private boolean addCycle(String imei, Date time, Integer newStatus) {
        String key = DeviceLockCode.DEVICE_CYCLE_LOCK + imei;
        boolean getLock = LockUtil.tryLock(key, 3, 10, TimeUnit.SECONDS);
        try {
            if (getLock) {
                //类型 1 在线记录 0 离线记录
                ContainerPO container = containerRep.findByChipImeiAndDelFlag(imei, 0);
                logs.debug("addCycle findByChipImei:{}", JsonUtil.toJsonString(container));
                Integer originStatus = OnlineStatus.ONLINE.getCode().equals(newStatus) ? OnlineStatus.OFFLINE.getCode() : OnlineStatus.ONLINE.getCode();
                // 如果container不为空 并且是在线转离线 或者离线转在线的时候  比如离线调用时候原来的售卖柜是在线才触发
                if (container != null && container.getOnlineStatus().equals(originStatus)) {
                    ContainerCyclePO cycle = new ContainerCyclePO();
                    cycle.setContainerId(container.getId());
                    cycle.setCreateTime(new Date());
                    cycle.setChipImei(imei);
                    cycle.setCycleType(newStatus);
                    cycle.setStartTime(time);
                    //查找最新记录补上结束时间
                    Long newestCycleId = cycleRep.getNewestCycleId(imei, originStatus);
                    int rs = 0;
                    if (OnlineStatus.ONLINE.getCode().equals(newStatus))
                        rs = containerRep.cabinetOnline(imei, time);
                    else
                        rs = containerRep.cabinetOffline(imei, time);
                    boolean modifySuccess = rs > 0;
                    if (modifySuccess) {
                        cycleRep.modifyNewestCycle(time, newestCycleId);
                        cycleRep.save(cycle);
                    }
                    return modifySuccess;
                }
            }
        } finally {
            LockUtil.unlock(key);
        }
        return false;
    }

    @Transactional
    public void updateCabinet(Long containerId, Integer battleLevel, Integer sleepStatus) {
        containerRep.updateCabinet(containerId, battleLevel, sleepStatus);
    }

    @Transactional
    public void updateCabinetCell(Integer ordinal, Long containerId, Integer distance, Integer inLimitStatus, Integer outLimitStatus, Integer lockStatus) {
        cellRepo.cabinetCell(ordinal, containerId, distance, inLimitStatus, outLimitStatus, lockStatus);
    }

//    public String selectVersion(String chipImei) {
//        return containerRep.selectVersion(chipImei);
//    }

    public void updateVersion(String imei,String version) {
        containerRep.updateVersion(imei, version );
    }

    public Date getUpdateTime(Long eventId) {
        return eventRepo.getUpdateTime(eventId);
    }

    @Transactional
    public void eventFinish(Long eventId) {
        eventRepo.eventFinish(eventId, new Date());
    }

    @Transactional
    public void updateEvent(Long eventId, String afterCmd) {
        eventRepo.updateEvent(eventId, afterCmd, new Date());
    }

    private static final Cache<Long, UpgradeFilePO> upgradeFilecache = CacheBuilder.newBuilder()
            .maximumSize(50) // 最大缓存数量
            .expireAfterAccess(120, TimeUnit.SECONDS) // 数据过期时间
            .build();

    public UpgradeFilePO getFile(Long fileId) {
        UpgradeFilePO otaFileFromCache = upgradeFilecache.getIfPresent(fileId);
        if (otaFileFromCache == null) {
            UpgradeFilePO upgradeFile = upgradeFileRepo.getFileById(fileId);
            upgradeFilecache.put(fileId, upgradeFile);
            return upgradeFile;
        }
        return otaFileFromCache;
    }

    @Transactional(rollbackFor = Exception.class)
    public void finishTask(Long infoId) {
        upgradeTaskRepo.finishTask(infoId);
        upgradeInfoRepo.finishTask(infoId);
    }

    public void updateBattle(Long id, int battleStatus, Date updateBattleTime) {
        containerRep.updateBattle(id,battleStatus,updateBattleTime);
    }
}
