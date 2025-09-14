package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestControler {

    @Autowired
    TestService testService;

    @GetMapping("/test-api")
    public String apiOne() {
        return testService.toString();
    }

}


// new Test().appOne() http:Ip:port/api-one
