package com.microservices2.controller;

import com.microservices2.client.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/main")
public class MainController {
    @Autowired
    private Client client;

    //http://localhost:8085/api/v1/main/call
    @GetMapping("/call")
    public String getInfoFromMicroservices1(){
        return client.getData();
    }
}
