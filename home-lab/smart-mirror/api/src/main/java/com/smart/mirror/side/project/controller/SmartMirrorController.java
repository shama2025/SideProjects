package com.smart.mirror.side.project.controller;

import com.smart.mirror.side.project.domain.SmartMirrorService;
import com.smart.mirror.side.project.dto.SmartMirrorUserChat;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("home-lab/smart-mirror")
public class SmartMirrorController {

    private SmartMirrorService smartMirrorService;

    public SmartMirrorController(SmartMirrorService smartMirrorService) {
        this.smartMirrorService = smartMirrorService;
    }

    @PostMapping
    public String getSmartMirrorResponse(@RequestBody SmartMirrorUserChat smartMirrorUserChat){
        return this.smartMirrorService.getSmartMirrorResponse(smartMirrorUserChat);
    }

}
