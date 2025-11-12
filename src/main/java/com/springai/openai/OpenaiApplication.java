package com.springai.openai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OpenaiApplication implements CommandLineRunner {

    ChatClient chatClient;

    public OpenaiApplication(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    public static void main(String[] args) {
		SpringApplication.run(OpenaiApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        String prompt = "What is the latest version of springboot?";
        ChatClient.ChatClientRequestSpec clientRequestSpec = chatClient.prompt(prompt);
        ChatClient.CallResponseSpec call = clientRequestSpec.call();
        System.out.println(call.content());
    }
}
