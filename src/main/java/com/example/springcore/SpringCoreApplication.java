package com.example.springcore;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringCoreApplication {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserMessagePrinter userMessagePrinter = context.getBean(UserMessagePrinter.class);
        userMessagePrinter.printMessage("StaryHroft");
    }

}
