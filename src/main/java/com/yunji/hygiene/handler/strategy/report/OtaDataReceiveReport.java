package com.yunji.hygiene.handler.strategy.report;

import com.yunji.hygiene.entity.domain.req.trans.OtaTransMsg;
import com.yunji.hygiene.entity.domain.resp.report.ReportMsg;
import com.yunji.hygiene.entity.domain.resp.report.UpgradeResp;
import com.yunji.hygiene.entity.dto.TransReportDTO;
import com.yunji.hygiene.entity.dto.UpGradeFileDTO;
import com.yunji.hygiene.entity.enums.TransEnum;
import com.yunji.hygiene.entity.po.UpgradeFilePO;
import com.yunji.hygiene.service.DeviceFileCache;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * @author : peter-zhu
 * @date : 2025/2/13 13:53
 * @description : TODO
 **/
@Service
@Slf4j
public class OtaDataReceiveReport extends AbsTranReportMsg {

    @Override
    public TransReportDTO handleReport(ChannelHandlerContext ctx, ReportMsg msg) {
        UpgradeResp r = (UpgradeResp) msg;
        UpGradeFileDTO upGradeFileData = DeviceFileCache.map().get(msg.getHeader().getImei());
        log.debug("OtaDataReceiveReport handleReport :{}", upGradeFileData);
        UpgradeFilePO file = deviceService.getFile(upGradeFileData.getFileId());
        byte[] fileBytes = file.getPack();
        OtaTransMsg otaTransMsg = new OtaTransMsg();
        otaTransMsg.setEventId(-1);
        otaTransMsg.setOtaId((byte) (r.getOtaId() + 1));
        otaTransMsg.setMessageType(TransEnum.OTA_DATA_RECEIVE.getIssueType());
        otaTransMsg.setMessageLength(fileBytes.length);
        int otaId = r.getOtaId();
        int startIndex = otaId * PACKET_SIZE; // 每个 OTA_ID 对应的起始位置
        int chunkSize = startIndex + PACKET_SIZE;
        int endIndex = Math.min(chunkSize, fileBytes.length); // 最后一个片段可能小于 segmentSize
        byte[] segment;
        if (endIndex < chunkSize) {
            segment = new byte[PACKET_SIZE];
            int remainingBytes = fileBytes.length - startIndex;  // 剩余的实际字节数
            System.arraycopy(fileBytes, startIndex, segment, 0, remainingBytes);
        } else {
            // 完整的片段，直接截取
            segment = Arrays.copyOfRange(fileBytes, startIndex, endIndex);
        }
        otaTransMsg.setPackageLength((short) (endIndex - startIndex));
        otaTransMsg.setChunk(segment);
        return new TransReportDTO(true, true, otaTransMsg);
    }

    @Override
    public ReportMsg getMsg(ByteBuf byteBuf) {
        return new UpgradeResp(byteBuf);
    }
}
