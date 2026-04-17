// service/ProdMessageService.java
package com.spantag.profiles.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")   // ← Only loaded when profile = prod
public class ProdMessageService implements MessageService {

    @Override
    public String getMessage() {
        return "Hello from PRODUCTION environment!";
    }
}