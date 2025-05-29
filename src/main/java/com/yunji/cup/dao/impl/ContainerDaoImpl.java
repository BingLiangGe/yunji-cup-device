package com.yunji.cup.dao.impl;

import com.github.yulichang.base.MPJBaseServiceImpl;
import com.yunji.cup.dao.IContainerDao;
import com.yunji.cup.entity.po.ContainerPO;
import com.yunji.cup.mapper.IContainerMapper;
import org.springframework.stereotype.Repository;

import java.util.Date;


/**
 * @author Mayn
 */
@Repository
public class ContainerDaoImpl extends MPJBaseServiceImpl<IContainerMapper, ContainerPO> implements IContainerDao {

    @Override
    public void updateVersion(String imei, String version) {
        lambdaUpdate().set(ContainerPO::getVersion,version).eq(ContainerPO::getChipImei,imei).update();
    }

    @Override
    public ContainerPO findByImei(String imei) {
        return lambdaQuery().eq(ContainerPO::getChipImei,imei).one();
    }

    @Override
    public void cabinetOffline(String imei, Date date) {
        lambdaUpdate().set(ContainerPO::getOfflineTime,date).set(ContainerPO::getOnlineStatus,0).eq(ContainerPO::getChipImei,imei).update();
    }

    @Override
    public void cabinetOnline(String imei, Date date) {
        lambdaUpdate().set(ContainerPO::getOnlineTime,date).set(ContainerPO::getOnlineStatus,1).eq(ContainerPO::getChipImei,imei).update();

    }

    @Override
    public void updateCabinet(Long containerId, Integer cgStatus, Integer rsStatus, Integer dpStatus, Integer sdStatus, Integer tiStatus, Integer apStatus, Integer rssi) {
        lambdaUpdate().set(ContainerPO::getCargoDoorStatus,cgStatus).set(ContainerPO::getReadSwitchStatus,rsStatus).set(ContainerPO::getDustProofDoorStatus,dpStatus)
                .set(ContainerPO::getShoppingDoorStatus,sdStatus).set(ContainerPO::getTrayInfraredStatus,tiStatus).set(ContainerPO::getAntiPinchInfraredStatus,apStatus)
                .set(ContainerPO::getRssi,rssi).eq(ContainerPO::getContainerId,containerId).update();
    }

    @Override
    public void addStrandedNum(Long containerId,Integer strandedNum,Long eventId) {
        baseMapper.addStrandedNum(containerId,strandedNum,eventId);
    }

    @Override
    public void clearStrandedNum(Long containerId) {
        baseMapper.clearStrandedNum(containerId);
    }
}
