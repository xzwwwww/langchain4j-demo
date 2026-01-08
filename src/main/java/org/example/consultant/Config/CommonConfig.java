package org.example.consultant.Config;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import org.example.consultant.AiService.ConsultantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommonConfig {
    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Autowired
    private ChatMemoryStore redischatMemoryStore;
//    @Bean
//    public ConsultantService consultantService(){
//        ConsultantService consultantService=AiServices.builder(ConsultantService.class)
//                .chatModel(openAiChatModel)
//                .build();
//        return consultantService;
//    }
    @Bean
    public ChatMemory chatMemory(){
        MessageWindowChatMemory messageWindowChatMemory=MessageWindowChatMemory.builder()
                .maxMessages(10)
                .build();
        return messageWindowChatMemory;
    }

    @Bean
    public ChatMemoryProvider chatMemoryProvider(){
        ChatMemoryProvider chatMemoryProvider= new ChatMemoryProvider() {
            @Override
            public ChatMemory get(Object memoryId) {
                return MessageWindowChatMemory.builder()
                        .maxMessages(10)
                        .id(memoryId)
                        .chatMemoryStore(redischatMemoryStore)
                        .build();
            }
        };
        return chatMemoryProvider;

    }
}
