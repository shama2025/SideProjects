package com.smart.mirror.side.project.dto;

import com.ethlo.time.DateTime;

import java.time.LocalDateTime;

public record SmartMirrorUserChat(int chatId,String question, byte[] imageBytes, LocalDateTime chatDateTime) {

    public SmartMirrorUserChat setChatId(int chatId){
        return new SmartMirrorUserChat(chatId,this.question,this.imageBytes,this.chatDateTime);
    }

}
