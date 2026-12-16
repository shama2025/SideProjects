package com.smart.mirror.side.project.data;

import com.smart.mirror.side.project.dto.SmartMirrorAiChat;
import com.smart.mirror.side.project.dto.SmartMirrorChat;
import com.smart.mirror.side.project.dto.SmartMirrorUserChat;

public interface SmartMirrorRepository {

    SmartMirrorUserChat createUserChat(SmartMirrorUserChat smartMirrorUserChat);

    SmartMirrorAiChat createAiChat(SmartMirrorAiChat smartMirrorAiChat);
    SmartMirrorChat createAiUserChat(int userChatId, int aiChatId);


}
