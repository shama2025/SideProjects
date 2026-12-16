package com.smart.mirror.side.project.dto;

public record SmartMirrorChat(int chatId, int userChatId, int aiChatId) {
    public SmartMirrorChat setChatId(int chatId){
        return new SmartMirrorChat(chatId,this.userChatId,this.aiChatId);
    }
}
