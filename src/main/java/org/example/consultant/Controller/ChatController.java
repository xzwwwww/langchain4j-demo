package org.example.consultant.Controller;

import org.example.consultant.AiService.ConsultantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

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
    @RequestMapping(value = "streamChat", produces = "text/html;charset=utf-8")
    public Flux<String> streamChat(String message, String memoryId) {
        Flux<String> result = consultantService.StreamChat(message, memoryId);
        return result;
    }
}
