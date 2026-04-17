// controller/MessageController.java
package com.spantag.profiles.controller;

import com.spantag.profiles.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    @Autowired
    private MessageService messageService;

    @Value("${app.name}")        
    private String appName;

    @Value("${app.db.url}")
    private String dbUrl;

    @GetMapping("/message")
    public String getMessage() {
        return messageService.getMessage();
    }

    @GetMapping("/info")
    public String getInfo() {
        return "App: " + appName + " | DB: " + dbUrl;
    }
}