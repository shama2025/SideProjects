package com.smart.mirror.side.project.data;

import com.smart.mirror.side.project.dto.SmartMirrorAiChat;
import com.smart.mirror.side.project.dto.SmartMirrorChatGroup;
import com.smart.mirror.side.project.dto.SmartMirrorUserChat;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class SmartMirrorChatHistoryWrapper implements RowMapper<SmartMirrorChatGroup> {
    @Override
    public SmartMirrorChatGroup mapRow(ResultSet rs, int rowNum) throws SQLException {

        SmartMirrorUserChat smartMirrorUserChat = new SmartMirrorUserChat(
          rs.getInt("u.chat_id"),
                rs.getString("u.question"),
                null,
                rs.getObject("u.chat_datetime",LocalDateTime.class)
        );

        SmartMirrorAiChat smartMirrorAiChat = new SmartMirrorAiChat(
                rs.getInt("a.chat_id"),
                rs.getString("a.response"),
                rs.getObject("a.chat_datetime",LocalDateTime.class)
        );


        return new SmartMirrorChatGroup(smartMirrorUserChat,smartMirrorAiChat);
    }
}
