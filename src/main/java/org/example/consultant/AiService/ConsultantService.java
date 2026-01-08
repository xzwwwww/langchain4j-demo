package org.example.consultant.AiService;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import org.example.consultant.AiService.PromptTemplate.SystemPromptTemplate;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,//手动装配
        chatModel = "openAiChatModel",//指定模型
        streamingChatModel = "openAiStreamingChatModel",
        //chatMemory = "chatMemory",//指定聊天记忆
        chatMemoryProvider ="chatMemoryProvider"
)
public interface ConsultantService {

    //用于一次聊天
    public String chat(String message);
    @SystemMessage("你是一个高级代码工程师，拥有高超的后端开发技术")
    //@SystemMessage(SystemPromptTemplate.SYSTEM_PROMPT_GENERATION_TEMPLATE)
    public Flux<String> StreamChat(@UserMessage String message, @MemoryId String memoryId);
}
