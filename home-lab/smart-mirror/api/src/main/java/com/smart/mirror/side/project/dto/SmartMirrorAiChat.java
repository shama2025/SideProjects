package com.smart.mirror.side.project.dto;

import com.ethlo.time.DateTime;

import java.time.LocalDateTime;

public record SmartMirrorAiChat(int chatId, String response, LocalDateTime chatDateTime) {
    public SmartMirrorAiChat setChatId(int chatId){
        return new SmartMirrorAiChat(chatId,this.response,this.chatDateTime);
    }
}
