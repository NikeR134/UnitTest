package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestExample {

    @Test
    public void testOne() {
        Assertions.assertTrue(true);
    }

    @Test
    public void testTwo() {
        Assertions.assertEquals(1, 1);
    }

    @Test
    public void testThree() {
        Assertions.assertNotNull(new Object());
    }
}