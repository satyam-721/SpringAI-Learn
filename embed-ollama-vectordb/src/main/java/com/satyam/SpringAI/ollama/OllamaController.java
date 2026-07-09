package com.satyam.SpringAI.ollama;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@RestController
public class OllamaController {

    private ChatClient chatClient;

    public OllamaController(OllamaChatModel chatModel) {
        this.chatClient = ChatClient.create(chatModel);
    }


    @GetMapping("/ollama/{message}")
    public String getResponse(@PathVariable String message){
        String response = chatClient
                .prompt(message)   //prompt() can be use to add message later
                .call()    //calling prompt
                .content();   //convert to string

        //to have more controll and other metadata, use ChatResponse

        ChatResponse chatResponse = chatClient
                .prompt(message)
                .call()
                .chatResponse();

        String response2 = chatResponse
                .getResult()
                .getOutput()
                .getText();

        //get metadata: Model Name
        System.out.println(chatResponse.getMetadata().getModel());
        System.out.println(chatResponse.getMetadata().getPromptMetadata().findByPromptIndex(0));

        return "Chat Client response:" + response2;
    }
}
