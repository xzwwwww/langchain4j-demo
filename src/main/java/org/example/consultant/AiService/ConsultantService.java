package org.example.consultant.AiService;

import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

//@AiService(
//        wiringMode = AiServiceWiringMode.EXPLICIT,//手动装配
//        chatModel = "openAiChatModel"//指定模型
//)
@AiService
public interface ConsultantService {
    //用于一次聊天
    public String chat(String message);
}
