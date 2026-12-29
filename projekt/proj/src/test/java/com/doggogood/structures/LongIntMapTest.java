package com.doggogood.structures;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class LongIntMapTest {

    @Test
    void should_ReturnValue_WhenKeyExists() {
        // Given
        LongIntMap map = new LongIntMap();

        // When
        map.put(10, 0);
        map.put(20, 1);
        map.put(30, 2);

        // Then
        assertEquals(0, map.get(10));
        assertEquals(1, map.get(20));
        assertEquals(2, map.get(30));
        assertEquals(3, map.size());
    }

    @Test
    void should_ReturnMinusOne_WhenKeyIsMissing() {
        // Given
        LongIntMap map = new LongIntMap();

        // Then
        assertEquals(-1, map.get(99));
        assertEquals(0, map.size());
    }

    @Test
    void should_ReplaceValue_WhenKeyExists() {
        // Given
        LongIntMap map = new LongIntMap();

        // When
        map.put(10, 0);
        map.put(10, 5);

        // Then
        assertEquals(5, map.get(10));
        assertEquals(1, map.size());
    }
}
