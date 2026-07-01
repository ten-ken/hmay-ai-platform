package com.hmay.ai.controller;
import com.hmay.common.result.R;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai")
public class ChatController {
    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/chat")
    public R<String> chat(@RequestParam String prompt) {
        String resp = chatClient.prompt().user(prompt).call().content();
        return R.success(resp);
    }

    @GetMapping(value = "/chat/stream", produces = "text/event-stream;charset=UTF-8")
    public Flux<String> chatStream(@RequestParam String prompt) {
        return chatClient.prompt().user(prompt).stream().content();
    }
}
