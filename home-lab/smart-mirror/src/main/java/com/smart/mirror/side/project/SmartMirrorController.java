package com.smart.mirror.side.project;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
    public String getSmartMirrorResponse(String question){
        return this.smartMirrorService.getSmartMirrorResponse(question);
    }

}
