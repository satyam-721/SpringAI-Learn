package com.satyam.SpringAI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.embedding.Embedding;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {

  /** this method has to be bind with a specific model */

//    @Autowired
//    private GoogleGenAiChatModel chatModel;
//
//
//    @GetMapping("/{message}")
//    public String getAnswer(@PathVariable String message){
//
//        String response = chatModel.call(message);
//        return "Response: "+response;
//
//    }


    /**  ChatClient is not binded with any AI ,
     *   it provides more type of responses
     */

    private ChatClient chatClient;
    //inject chatClient ourself, spring only injects chatmodel


//    public OpenAIController(GoogleGenAiChatModel chatModel) {
       /**we can use diffent conf file to configure chatmodel, here lets keep this simple*/
//        this.chatClient = ChatClient.
//                create(chatModel);
//    }

    //we can even use chatClient.Builder to automatically fetch the model from configuration , but it can only usse if project uses only 1 model
    ChatMemory chatMemory = MessageWindowChatMemory.builder().build();   //store conversation histroy(shared between all users)
/**    public Controller(ChatClient.Builder builder){
//        this.chatClient = builder
//                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())  //this class writes/read from that memory
//                .build();
//    } */

    @GetMapping("/ask/{message}")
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

        return "Chat Client response:" + response2;
    }



}
