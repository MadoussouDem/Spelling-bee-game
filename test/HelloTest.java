

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import graphicsExample.Hello;


public class HelloTest {
    private Hello hello;

    @BeforeEach
    void setUp() throws Exception {
        hello = new Hello();
    }

    @Test
    void testHello() {
        assertEquals("hello", hello.hello());
    }

}

