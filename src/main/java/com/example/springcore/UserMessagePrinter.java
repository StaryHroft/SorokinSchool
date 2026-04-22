package com.example.springcore;

import org.springframework.beans.factory.annotation.Autowired;

public class UserMessagePrinter {
    private final UserMessageService userMessageService;

//    @Autowired
    public UserMessagePrinter(UserMessageService userMessageService) {
        this.userMessageService = userMessageService;
    }

    public void printMessage(String name){
        System.out.println(userMessageService.createMessage(name));
    }
}
