package com.yunji.cup.handler.strategy.report;

import com.yunji.cup.entity.domain.req.trans.OtaTransMsg;
import com.yunji.cup.entity.domain.resp.report.ReportMsg;
import com.yunji.cup.entity.domain.resp.report.UpgradeResp;
import com.yunji.cup.entity.dto.TransReportDTO;
import com.yunji.cup.entity.dto.UpGradeFileDTO;
import com.yunji.cup.entity.po.UpgradeFilePO;
import com.yunji.cup.service.DeviceFileCache;
import com.yunji.cup.service.DeviceService;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;

/**
 * @author : peter-zhu
 * @date : 2025/2/13 13:51
 * @description : TODO
 **/
@Service
@Slf4j
public class OtaReadyReport extends AbsTranReportMsg {

    @Resource
    private DeviceService deviceService;

    @Override
    public TransReportDTO handleReport(ChannelHandlerContext ctx, ReportMsg msg) {
//        UpgradeResp resp = (UpgradeResp) msg;
//        if (DeviceConstant.SUCCESS.equals(resp.getResult())) {
//            OtaTransMsg otaTransMsg = new OtaTransMsg();
//            otaTransMsg.setEventId(-1);
//            log.debug("OtaReadyReport handleReport msg :{}", JsonUtil.toJsonString(msg));
//            UpGradeFileDTO upGradeFileData = DeviceFileCache.getInfo(msg.getHeader().getImei());
//            log.debug("OtaReadyReport handleReport success :{}", upGradeFileData);
//            UpgradeFilePO file = deviceService.getFile(upGradeFileData.getFileId());
//            byte[] fileBytes = file.getPack();
//            otaTransMsg.setMessageType(TransEnum.OTA_DATA_RECEIVE.getIssueType());
//            otaTransMsg.setMessageLength(fileBytes.length);
//            //otaTransMsg.setPackageLength((short) PACKET_SIZE);
//            otaTransMsg.setOtaId((byte) 1);
//            byte[] chunk = Arrays.copyOfRange(fileBytes, 0, PACKET_SIZE);
//            otaTransMsg.setChunk(chunk);
//            return new TransReportDTO(true, true, otaTransMsg);
//        } else
//            log.error("OtaReadyReport handleReport fail upgrade data:{}", JsonUtil.toJsonString(resp));
        return null;
    }

    @Override
    public ReportMsg getMsg(ByteBuf byteBuf) {
        return new UpgradeResp(byteBuf);
    }
}

