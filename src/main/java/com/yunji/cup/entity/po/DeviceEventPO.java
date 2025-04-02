package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.cup.entity.po.common.BasePO;
import lombok.*;


@TableName("tl_device_event")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceEventPO extends BasePO {
    @TableId(type = IdType.AUTO)
    private Long eventId;

    private String eventParam;
    private Long eventDataId;
    private String eventDataCode;
    private String eventType;
    private String eventCmd;
    private String imei;
    private Long belongId;
    private Long userId;
    private String userType;
    private String realName;
    private String phone;
    private Long agentId;
    private String agentName;
    private Long siteId;
    private String siteName;
    private Long locationId;
    private String locationName;
    private Long containerId;
    private String containerName;
    private Integer ordinal;
    private Integer lackStatus;
    private Long productId;
    private String productName;
    private String sku;
    private String beforeCmd;
    private String afterCmd;
    private Integer finishStatus;

}