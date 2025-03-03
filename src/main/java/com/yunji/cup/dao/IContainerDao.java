package com.yunji.cup.dao;

import com.github.yulichang.base.MPJBaseService;
import com.yunji.cup.entity.po.ContainerPO;

import javax.annotation.Resource;
import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2025/1/22 10:41
 * @description : TODO
 */
public interface IContainerDao extends MPJBaseService<ContainerPO> {

    public Integer cabinetOnline(Integer onlineStatus,String chip);

}
