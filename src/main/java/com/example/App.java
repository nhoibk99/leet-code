package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello from leet-code!");
    }

    public static String greet(String name) {
        if (name == null || name.isBlank()) {
            return "Hello";
        }
        return "Hello, " + name + "!";
    }
}
