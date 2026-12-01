package com.example.victim;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class HelloControllerTest {

    @InjectMocks
    private HelloController controller;

    @Test
    void helloReturnsCorrectString() {
        String result = controller.hello();
        assertThat(result).isEqualTo("Hello, world!");
    }
}