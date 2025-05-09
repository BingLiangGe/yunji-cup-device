package com.yunji.cup.entity.dto;

import com.google.common.collect.Lists;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class CupDeviceInfoDTO extends DeviceInfoDTO implements ICommonDeviceInfo, Serializable {
    private static final long serialVersionUID = 1L;
    //  是否开关 1-关 2-开 3-异常
    private Integer topInfraredStatus;       // 补货仓顶部红外状态
    private Integer bottomInfraredStatus;    // 补货仓底部红外状态

    @Override
    public List<ICommonDeviceDetail> getDetailList() {
        List<ICommonDeviceDetail> a = Lists.newArrayList();
        a.add(new ICommonDeviceDetail() {
            @Override
            public Integer getOrdinal() {
                return 1;
            }

            @Override
            public DeviceCellDetailDTO getCellDetail() {
//                CabinetCacheDTO cabinet = CabinetCache.getCabinet(CupDeviceInfoDTO.this.getImei());
//                ContainerCell cell = CabinetCache.getCellList(cabinet.getContainerId()).get(0);
//                BigDecimal bottomHeight = ProductCache.getBottomHeight(cell.getProductId());
//                return CabinetCalculate.getEventQuantity(cabinet,cell, CupDeviceInfoDTO.this.distance-bottomHeight.intValue());
                return new DeviceCellDetailDTO();
            }
        });
        return a;
    }
}
