package com.allibou.example;

import org.springframework.stereotype.Component;

@Component
public class MyFirstClass {

    private String message;

    public MyFirstClass() {
        this.message = "default";
    }

    public MyFirstClass(String message) {
        this.message = message;
    }

    public String sayHello() {
        return "Hello from MyFirstClass! " + message;
    }

    public String sayhello() {
        return "Hello from sayhello()! " + message;
    }
}
