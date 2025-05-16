package com.yunji.cup.web;

import com.yunji.cup.config.ChannelManager;
import com.yunji.cup.entity.dto.DropCupCommandDTO;
import com.yunji.cup.entity.dto.ExtendCommandDTO;
import com.yunji.cup.entity.dto.UpgradeCommandDTO;
import com.yunji.cup.response.Response;
import com.yunji.cup.response.ResponseHelper;
import com.yunji.cup.service.DeviceCallService;
import com.yunji.cup.service.DeviceService;
import com.yunji.cup.util.JsonUtil;
import io.netty.channel.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Map;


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

    @PostMapping(value = "/command")
    public Response<String> command(@RequestBody @Valid DropCupCommandDTO cmd) {
//        boolean ping = deviceCallService.ping(cmd.getImei(), false);
//        if (ping) {
            boolean command = deviceCallService.command(cmd);
            if (command)
                return ResponseHelper.success();
//        }
        return ResponseHelper.failure("指令下达失败:" + cmd.getImei());
    }

    @PostMapping(value = "/upgrade")
    public Response<String> upgrade(@RequestBody @Valid UpgradeCommandDTO cmd) {
        log.debug("DeviceController upgrade :{}", JsonUtil.toJsonString(cmd));
        boolean ping = deviceCallService.ping(cmd.getImei(), false);
        if (ping) {
            boolean command = deviceCallService.command(cmd);
            if (command)
                return ResponseHelper.success();
        }
        return ResponseHelper.failure("升级失败:" + cmd.getImei());
    }

    @GetMapping(value = "/status/{imei}")
    public boolean status(@PathVariable String imei) {
        log.info("DeviceCupController status params:{}", imei);
        boolean online = ChannelManager.online(imei);
        if (online)
            return deviceCallService.ping(imei, true);
        return false;
    }


    @GetMapping(value = "/statusList")
    public Map<String, Channel> statusList() {
        return ChannelManager.getChannelMap();
    }
}
