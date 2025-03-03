package com.yunji.cup.handler.strategy.report;

import com.yunji.cup.entity.domain.resp.report.ReportMsg;
import com.yunji.cup.entity.dto.TransReportDTO;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author : peter-zhu
 * @date : 2025/2/13 13:53
 * @description : TODO
 **/
@Service
@Slf4j
public class OtaDataEopReport extends AbsTranReportMsg {
    @Override
    public TransReportDTO handleReport(ChannelHandlerContext ctx, ReportMsg msg) {
//        String imei = msg.getHeader().getImei();
//        log.info("【智能柜】升级完成芯片码：{}", imei);
//        UpGradeFileDTO upGradeFileData = DeviceFileCache.map().get(imei);
//        deviceService.finishTask(upGradeFileData.getInfoId());
//        SystemUtil.redisCache().delete(DeviceCacheCode.DEVICE_UPGRADE + imei);
//        //删除升级任务
//        SystemUtil.redisCache().delete(DeviceCacheCode.DEVICE_UPGRADE_TASK + imei);
//        // 解锁任务key
//        LockUtil.unLockWithoutThread(DeviceLockCode.CABINET_UPGRADE_LOCK + imei);
//        DeviceFileCache.map().remove(imei);
//        OtaTransMsg otaTransMsg = new OtaTransMsg();
//        otaTransMsg.setMessageType(TransEnum.OTA_DATA_EOP.getIssueType());
//        otaTransMsg.setEventId(-1);
//        otaTransMsg.setChunk(new byte[0]);
//        return new TransReportDTO(true, true, otaTransMsg);
        return null;
    }
}
