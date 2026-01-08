package org.example.consultant.Controller;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.example.consultant.AiService.ConsultantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
//    @Autowired
//    private OpenAiChatModel openAiChatModel;
//    @RequestMapping("/chat")
//    public String chat(String message) {
//        String result=openAiChatModel.chat(message);
//        return result;
//    }
    @Autowired
    private ConsultantService consultantService;
    @RequestMapping("/chat")
    public String chat(String message) {
        String result=consultantService.chat(message);
        return result;
    }
}
