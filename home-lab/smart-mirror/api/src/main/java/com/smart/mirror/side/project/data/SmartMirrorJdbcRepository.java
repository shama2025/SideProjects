package com.smart.mirror.side.project.data;

import com.smart.mirror.side.project.dto.SmartMirrorAiChat;
import com.smart.mirror.side.project.dto.SmartMirrorChat;
import com.smart.mirror.side.project.dto.SmartMirrorChatGroup;
import com.smart.mirror.side.project.dto.SmartMirrorUserChat;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SmartMirrorJdbcRepository implements SmartMirrorRepository{

    private final JdbcClient jdbcClient;

    public SmartMirrorJdbcRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public SmartMirrorUserChat createUserChat(SmartMirrorUserChat smartMirrorUserChat) {
        final String sql = """
                insert into user_chat(question, chat_datetime)
                values(:question, :chat_datetime)
                """;
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcClient.sql(sql)
                .param("question",smartMirrorUserChat.question())
                .param("chat_datetime",smartMirrorUserChat.chatDateTime())
                .update(keyHolder,"chat_id");

        return smartMirrorUserChat.setChatId(keyHolder.getKey().intValue());
    }

    @Override
    public SmartMirrorAiChat createAiChat(SmartMirrorAiChat smartMirrorAiChat) {
        final String sql = """
                insert into ai_chat(response, chat_datetime)
                values(:response, :chat_datetime)
                """;
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcClient.sql(sql)
                .param("response",smartMirrorAiChat.response())
                .param("chat_datetime",smartMirrorAiChat.chatDateTime())
                .update(keyHolder,"chat_id");

        return smartMirrorAiChat.setChatId(keyHolder.getKey().intValue());
    }

    @Override
    public SmartMirrorChat createAiUserChat(int userChatId, int aiChatId) {
        final String sql = """
                insert into chat(user_chat_id, ai_chat_id)
                values(:userChatId, :aiChatId)
                """;
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcClient.sql(sql)
                .param("userChatId",userChatId)
                .param("aiChatId",aiChatId)
                .update(keyHolder,"chat_id");

        return new SmartMirrorChat(keyHolder.getKey().intValue(),userChatId,aiChatId);

    }

    @Override
    public List<SmartMirrorChatGroup> fetchAllchats() {
        final String sql = """
                select u.chat_id,u.question,u.chat_datetime, a.chat_id,a.response, a.chat_datetime
                from user_chat u
                inner join ai_chat a on a.chat_id = u.chat_id;
                """;

        return jdbcClient.sql(sql)
                .query(new SmartMirrorChatHistoryWrapper())
                .list();
    }
}
