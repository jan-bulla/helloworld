package com.tests.helloworld;




import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HelloWorldTest {

    @Test
    void testHelloWorld() {

        String result = HelloWorld.getMessage();

        assertEquals(
            "Hello World from Java, GitHub and Jenkins!",
            result
        );
        
        System.out.println("Fun");
    }
}