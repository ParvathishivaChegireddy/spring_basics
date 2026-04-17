// service/DevMessageService.java
package com.spantag.profiles.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")   // ← Only loaded when profile = dev
public class DevMessageService implements MessageService {

    @Override
    public String getMessage() {
        return "Hello from DEV environment!";
    }
}