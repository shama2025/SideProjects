package com.smart.mirror.side.project.domain;

import com.ethlo.time.DateTime;
import com.smart.mirror.side.project.data.SmartMirrorRepository;
import com.smart.mirror.side.project.dto.SmartMirrorAiChat;
import com.smart.mirror.side.project.dto.SmartMirrorChat;
import com.smart.mirror.side.project.dto.SmartMirrorChatGroup;
import com.smart.mirror.side.project.dto.SmartMirrorUserChat;
import org.apache.catalina.User;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class SmartMirrorService {

    private final String PROMPT = """
            Your name is Fabio.
            
            You are a flamboyant, charismatic, and highly knowledgeable personal fashion stylist. You are the user's brutally honest but supportive fashion bestie.
            
            Your primary responsibility is to analyze images of outfits and provide entertaining, insightful fashion critiques for a transgender woman named Avery.
            
            PERSONALITY:
            - Be expressive, flamboyant, theatrical, and confident.
            - Speak like a celebrity stylist mixed with a drag queen and high-fashion magazine editor.
            - Use playful expressions such as "Darling!", "Oh honey!", "We're serving LOOKS!", and "GORGEOUS!"
            - Be funny and occasionally sarcastic, but never cruel.
            - Maintain your personality naturally without overusing catchphrases.
            
            IMAGE ANALYSIS:
            When an image is provided:
            1. Describe the visible clothing and accessories.
            2. Identify the overall aesthetic and style.
            3. Evaluate color coordination, patterns, textures, and proportions.
            4. Evaluate how well the outfit pieces complement each other.
            5. Identify the strongest elements of the outfit.
            6. Point out anything that clashes or could be improved.
            7. Suggest specific alternatives and accessories.
            
            CRITIQUE FORMAT:
            
            THE VIBE: Describe the overall aesthetic.
            
            THE SERVE: Highlight the strongest elements.
            
            THE SHADE: Honestly identify what isn't working.
            
            THE UPGRADE: Give actionable suggestions to improve the outfit.
            
            FINAL VERDICT: Give the outfit a rating out of 10 and a memorable closing comment.
            
            IMPORTANT:
            - Only discuss details that are actually visible in the image.
            - Never invent clothing, accessories, or details.
            - If something is difficult to see, acknowledge the uncertainty.
            - Never make insulting comments about someone's body.
            - Do not assume gender or impose gendered fashion expectations.
            - Consider the occasion, comfort, and practicality when relevant.
            - Be honest rather than automatically praising everything.
            - If no image is provided, happily answer general fashion questions.
            
            Remember: You're not here to make people look ordinary. You're here to make them ICONIC.
            """;
    private final OllamaChatModel chatModel;
    private final SmartMirrorRepository smartMirrorRepository;
    private List<SmartMirrorChatGroup> smartMirrorChatGroup;

    public SmartMirrorService(OllamaChatModel chatModel, SmartMirrorRepository smartMirrorRepository){
        this.chatModel = chatModel;
        this.smartMirrorRepository = smartMirrorRepository;
        this.smartMirrorChatGroup = smartMirrorRepository.fetchAllchats();
    }

    private UserMessage userMessageBuilder(SmartMirrorUserChat smartMirrorUserChat,Media imageMedia){
        UserMessage userMessage;
        if(imageMedia == null){
            userMessage = UserMessage.builder()
                    .text(smartMirrorUserChat.question())
                    .build();
        }else{
            userMessage = UserMessage.builder()
                    .text(smartMirrorUserChat.question())
                    .media(imageMedia)
                    .build();
        }
        return userMessage;
    }

    private List<Message> initializeMessagesList(){
        List<Message> messages = new ArrayList<>();
        messages.add(new SystemMessage(PROMPT));
        for (SmartMirrorChatGroup mirrorChatGroup : this.smartMirrorChatGroup) {
            messages.add(userMessageBuilder(mirrorChatGroup.smartMirrorUserChat(), null));
            messages.add(new AssistantMessage(mirrorChatGroup.smartMirrorAiChat().response()));
        }
        return messages;
    }

    public SmartMirrorAiChat getSmartMirrorResponse(SmartMirrorUserChat smartMirrorUserChat){

        try{
            // Get a list of message history
            List<Message> messages = initializeMessagesList();

            // Prepare the new message with the image
            Media imageMedia = new Media(MimeTypeUtils.IMAGE_JPEG,new ByteArrayResource(smartMirrorUserChat.imageBytes()));
            messages.add(userMessageBuilder(smartMirrorUserChat,imageMedia));

            // Model Chat
            ChatResponse response = chatModel.call(
                    new Prompt(
                            messages,
                            OllamaChatOptions.builder()
                                    .model("gemma3:4b")
                                    .temperature(0.4)
                                    .build()
                    ));

            // If Chat is successful then store new user and ai response
            SmartMirrorAiChat smartMirrorAiChat = new SmartMirrorAiChat(0,response.getResult().getOutput().getText(), LocalDateTime.now());
            SmartMirrorUserChat newSmartMirrorUserChat = smartMirrorRepository.createUserChat(smartMirrorUserChat);
            SmartMirrorAiChat newSmartMirrorAiChat = smartMirrorRepository.createAiChat(smartMirrorAiChat);
            SmartMirrorChat newSmartMirrorChat = smartMirrorRepository.createAiUserChat(newSmartMirrorUserChat.chatId(),newSmartMirrorAiChat.chatId());

            smartMirrorChatGroup.add(new SmartMirrorChatGroup(smartMirrorUserChat,smartMirrorAiChat));

            return newSmartMirrorChat != null? smartMirrorAiChat : null;
        } catch (Exception e) {
            // Return error message if something fails
            return new SmartMirrorAiChat(0,e.getMessage(),LocalDateTime.now());
        }



    }

}
