package com.yunji.cup.dao;

import com.github.yulichang.base.MPJBaseService;
import com.yunji.cup.entity.po.ContainerPO;

import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2025/1/22 10:41
 * @description : TODO
 */
public interface IContainerDao extends MPJBaseService<ContainerPO> {

    void updateVersion(String imei, String version);

    ContainerPO findByImei(String imei);

    void cabinetOffline(String imei, Date date);

    void cabinetOnline(String imei, Date date);

    void updateCabinet(Long containerId, Integer cgStatus, Integer rsStatus, Integer dpStatus, Integer sdStatus, Integer tiStatus, Integer apStatus, Integer rssi);

    void addStrandedNum(Long containerId,Integer strandedNum,Long eventId);

    void clearStrandedNum(Long containerId);
}
