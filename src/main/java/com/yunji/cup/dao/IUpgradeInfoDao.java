package com.yunji.cup.dao;

import com.github.yulichang.base.MPJBaseService;
import com.yunji.cup.entity.po.UpgradeInfoPO;

/**
 * @author : peter-zhu
 * @date : 2025/2/15 17:28
 * @description : TODO
 **/
public interface IUpgradeInfoDao extends MPJBaseService<UpgradeInfoPO> {

    void finishTask(Long infoId);
}
