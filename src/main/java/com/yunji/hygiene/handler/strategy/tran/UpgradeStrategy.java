package com.yunji.hygiene.handler.strategy.tran;

import com.yunji.hygiene.constant.DeviceConstant;
import com.yunji.hygiene.entity.domain.req.jt808.TransMsg;
import com.yunji.hygiene.entity.domain.req.trans.OtaReadyTransMsg;
import com.yunji.hygiene.entity.dto.HygieneCommandDTO;
import com.yunji.hygiene.entity.dto.UpGradeFileDTO;
import com.yunji.hygiene.entity.dto.UpgradeCommandDTO;
import com.yunji.hygiene.entity.enums.TransEnum;
import com.yunji.hygiene.entity.po.UpgradeFilePO;
import com.yunji.hygiene.service.DeviceFileCache;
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
    public TransMsg strategyTranMsg(HygieneCommandDTO writeData) {
        UpgradeCommandDTO dto = (UpgradeCommandDTO) writeData;
        OtaReadyTransMsg rs = new OtaReadyTransMsg();
        rs.setEventId(-1);
        rs.setMessageType(TransEnum.OTA_READY.getIssueType());
        UpgradeFilePO file = deviceService().getFile(dto.getFileId());
        String versionPrefix = file.getFactoryBrand() + "-" + DeviceConstant.PROJECT_CODE + "-"
                + file.getModelType() + "-" + file.getChipType();
        rs.setVersionPrefix(versionPrefix);
        UpGradeFileDTO upGradeFileData = new UpGradeFileDTO();
        upGradeFileData.setImei(writeData.getImei());
        upGradeFileData.setFileId(dto.getFileId());
        upGradeFileData.setInfoId(dto.getInfoId());
        upGradeFileData.setVersion(file.getVersion());
        upGradeFileData.setVersionPrefix(versionPrefix);
        DeviceFileCache.createInfo(upGradeFileData);
        log.info("UpgradeStrategy strategyTranMsg ready upgrade data:{}", upGradeFileData);
//        if (channel != null)
//            channel.attr(ChannelManager.FILE_DATA_KEY).set(upGradeFileData);
        return rs;
    }
}
