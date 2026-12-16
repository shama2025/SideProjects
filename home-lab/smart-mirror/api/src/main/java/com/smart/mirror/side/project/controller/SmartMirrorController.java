package com.smart.mirror.side.project.controller;

import com.smart.mirror.side.project.domain.SmartMirrorService;
import com.smart.mirror.side.project.dto.SmartMirrorAiChat;
import com.smart.mirror.side.project.dto.SmartMirrorUserChat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<SmartMirrorAiChat> getSmartMirrorResponse(@RequestBody SmartMirrorUserChat smartMirrorUserChat){
        return new ResponseEntity<>(this.smartMirrorService.getSmartMirrorResponse(smartMirrorUserChat), HttpStatus.CREATED);
    }

}
