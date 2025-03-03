package com.yunji.cup.handler.strategy.tran;

import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import com.yunji.cup.entity.domain.req.trans.OtaReadyTransMsg;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.entity.dto.UpgradeCommandDTO;
import com.yunji.cup.entity.enums.TransEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author : peter-zhu
 * @date : 2025/2/12 15:03
 * @description : TODO
 **/
public class UpgradeStrategy implements ITransMsgStrategy {


    private static final Logger log = LoggerFactory.getLogger(UpgradeStrategy.class);

    @Override
    public TransMsg strategyTranMsg(DropCupCommandDTO writeData) {
        UpgradeCommandDTO dto = (UpgradeCommandDTO) writeData;
        OtaReadyTransMsg rs = new OtaReadyTransMsg();
        rs.setEventId(-1);
        rs.setMessageType(TransEnum.OTA_READY.getIssueType());
//        UpgradeFilePO file = deviceService().getFile(dto.getFileId());
//        String versionPrefix = file.getFactoryBrand() + "-" + DeviceConstant.PROJECT_CODE + "-"
//                + file.getModelType() + "-" + file.getChipType();
//        rs.setVersionPrefix(versionPrefix);
//        UpGradeFileDTO upGradeFileData = new UpGradeFileDTO();
//        upGradeFileData.setImei(writeData.getImei());
//        upGradeFileData.setFileId(dto.getFileId());
//        upGradeFileData.setInfoId(dto.getInfoId());
//        upGradeFileData.setVersion(file.getVersion());
//        upGradeFileData.setVersionPrefix(versionPrefix);
//        DeviceFileCache.createInfo(upGradeFileData);
//        log.info("UpgradeStrategy strategyTranMsg ready upgrade data:{}", upGradeFileData);
//        if (channel != null)
//            channel.attr(ChannelManager.FILE_DATA_KEY).set(upGradeFileData);
        return rs;
    }
}
