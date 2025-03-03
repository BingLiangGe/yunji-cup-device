package com.yunji.cup.web;

import com.yunji.cup.service.DeviceCallService;
import com.yunji.cup.service.DeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;


/**
 * @author : peter-zhu
 * @date : 2024/12/28 16:40
 * @description : TODO
 **/
@RestController
@RequestMapping("/device/cup")
@Slf4j
public class DeviceController {

    @Resource
    private DeviceCallService deviceCallService;

    @Resource
    private DeviceService deviceService;

}
