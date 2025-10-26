package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void greet_withName_returnsGreeting() {
        assertEquals("Hello, Alice!", App.greet("Alice"));
    }

    @Test
    void greet_blank_returnsHello() {
        assertEquals("Hello", App.greet(""));
        assertEquals("Hello", App.greet(null));
    }
}
