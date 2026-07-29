package com.spring.ai.first.demo_ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	

    private final ChatClient chatClient;
    
    public Controller(ChatClient.Builder builder) {
    	this.chatClient=builder.build();
    	
    }
	
	
	@GetMapping("/chat")
	public String ask() {
		return chatClient.prompt("what is java")
				.call()
                .content();

	}

}
