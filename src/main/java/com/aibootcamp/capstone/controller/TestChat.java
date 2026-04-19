package com.aibootcamp.capstone.controller;


import com.aibootcamp.capstone.mysql.entity.Order;
import com.aibootcamp.capstone.mysql.entity.Product;
import com.aibootcamp.capstone.mysql.entity.User;
import com.aibootcamp.capstone.service.*;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.vectorstore.VectorStore;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
public class TestChat {

    private final ChatClient chatClient;
    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;
    private final VectorStore vectorStore;
    private final DocumentUploadService documentUploadService;
    private final RagService ragService;
    private final LogTokenService logTokenService;

    @Value("classpath:/instructions.st")
    private Resource instructionsResource;

    @Value("classpath:/system-prompt.st")
    private Resource systemPromptResource;

    @GetMapping("/chat")
     public String testChat(@RequestParam String message) {
         return chatClient.prompt()
                 .user(message)
                 .call()
                 .content();
     }

     @PostMapping("/chatbot")
     public String testChatBot(@RequestParam String userquery,
                               @RequestParam int userid,
                               @RequestParam int orderid) {

         ChatResponse chatResponse =  chatClient.prompt()
                 .system(systemPromptResource)
                 .toolNames("orderDetails","currentDateTime","orderTroubleshooting")
                 .user(u -> u.text(instructionsResource)
                         .param("userid", userid)
                         .param("orderid", orderid)
                         .param("userquery", userquery))
                 .advisors(spec -> spec.param("CONVERSATION_ID",userid))
                 .call()
                 .chatResponse();

         // Extract and log token usage metadata
         Usage usage = chatResponse.getMetadata().getUsage();
         logTokenService.logTokenUsage(userquery, usage);

         return chatResponse.getResult().getOutput().getText();
     }



     // rest endpoints to test the individual services and database access

     @GetMapping("userinfo")
     public ResponseEntity<User> testUserInfo(@RequestParam("userId") Integer userId) {
         return userService.getUserById(userId);

     }

    @GetMapping("productinfo")
    public ResponseEntity<Product> testProductInfo(@RequestParam("productId") Integer productId) {
        return productService.getProductById(productId);

    }

    @GetMapping("orderinfo")
    public ResponseEntity<Order> testOrderInfo(@RequestParam("orderId") Integer orderId) {
        return orderService.getOrderById(orderId);
    }

    @PostMapping("/upload-instructions")
    public ResponseEntity<String> uploadInstructions(@RequestParam("file") MultipartFile file) {
       return documentUploadService.uploadInstructions(file);
    }

    @GetMapping("/retrieve-instructions")
    public ResponseEntity<String> retrieveInstructions(@RequestParam("query") String query) {
        return ragService.retrieveInstructions(query);
    }

}
