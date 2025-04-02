package com.yunji.cup.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cup.entity.po.UpgradeTaskPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface IUpgradeTaskMapper extends MPJBaseMapper<UpgradeTaskPO> {
    @Update("UPDATE tt_upgrade_task ts SET ts.task_status = 3,ts.close_time = NOW() " +
            " WHERE ts.task_code = ( SELECT task_code FROM tb_upgrade_info WHERE info_id = #{infoId}) " +
            " AND NOT EXISTS ( SELECT  inf.info_id FROM tb_upgrade_info inf WHERE ts.task_code = inf.task_code" +
            " AND inf.info_status IN (0,1,2) )")
    void finishTask(Long infoId);
}
