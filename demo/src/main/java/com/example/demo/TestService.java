package com.example.demo;

import org.springframework.stereotype.Service;


@Service
public class TestService {
    
    public String getMsg1() {
        return "message one from TestService->getMsg1 method";
    }

    public String getMsg2() {
        return "message one from TestService->getMsg2 method";
    }
}
