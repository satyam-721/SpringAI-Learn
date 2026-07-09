package com.satyam.SpringAI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class PromptTemplateController {

    private ChatClient chatClient;

    public PromptTemplateController(GoogleGenAiChatModel chatModel){
        this.chatClient = ChatClient.create(chatModel);
    }

    @GetMapping("/template/joke")
    public String getAnswer(@RequestParam String type, @RequestParam String quantity, @RequestParam String lang){

        String tempt = """
                tell me {quantity} jokes based on {type} in {lang} language
                """;
        PromptTemplate promptTemplate = new PromptTemplate(tempt);
        Prompt prompt = promptTemplate.create(Map.of("quantity",quantity,"type",type,"lang",lang));

        String response = chatClient
                .prompt(prompt)
                .call()
                .content();

        return response;
    }

    /**To implement archtitectural sepration */
    @GetMapping("template/tip")
    public String getTip(@RequestParam String type, @RequestParam String topic, @RequestParam String explanation){
        String systemTemplate = """
                you are a {type} professor which understand user and guide them accordingly.
                """;
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate(systemTemplate);
        Message systemMessage = systemPromptTemplate.createMessage(Map.of(
                "type", type
        ));

        String userTemplate = "Help me with {topic} and provide {explanation} explanation";
        PromptTemplate promptTemplate = new PromptTemplate(userTemplate);
        Message userMessage = promptTemplate.createMessage(Map.of(
                "topic", topic,
                "explanation", explanation
        ));


        Prompt prompt = new Prompt(List.of(systemMessage,userMessage));
        String response = chatClient
                .prompt(prompt)
                .call()
                .content();

        return response;
    }

}
