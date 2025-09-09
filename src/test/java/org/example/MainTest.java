package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void metod1() {
        assertEquals(0,Main.Metod1(0,5));
        assertEquals(-15, Main.Metod1(3,-5));
        assertEquals(0,Main.Metod1(0,7));
        assertEquals(6,Main.Metod1(2,3));
    }

    @Test
    void metod2() {
        assertEquals(21,Main.Metod2(3,7));
        assertEquals(-12, Main.Metod2(-3,7));
        assertEquals(10,Main.Metod2(2,5));
        assertEquals(-21,Main.Metod2(3,-7));
    }

    @Test
    void metod3() {
        assertEquals(0,Main.Metod3(0,12));
        assertEquals(-36, Main.Metod3(-3,12));
        assertEquals(8,Main.Metod3(2,4));
        assertEquals(50,Main.Metod3(-5,10));
    }
}