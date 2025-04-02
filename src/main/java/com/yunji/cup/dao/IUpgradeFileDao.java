package com.yunji.cup.dao;


import com.github.yulichang.base.MPJBaseService;
import com.yunji.cup.entity.po.UpgradeFilePO;

/**
 * @author : peter-zhu
 * @date : 2025/2/14 09:58
 * @description : TODO
 **/
public interface IUpgradeFileDao extends MPJBaseService<UpgradeFilePO> {

    void finishTask(Long infoId);
}
