package vn.iotstar.controller;


import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import vn.iotstar.model.Message;

@Controller
public class ChatController {

    @MessageMapping("/send")       // Client gửi tới /app/send
    @SendTo("/topic/messages")     // Server gửi lại cho tất cả client đăng ký /topic/messages
    public Message sendMessage(Message message) {
        return message;
    }
}
