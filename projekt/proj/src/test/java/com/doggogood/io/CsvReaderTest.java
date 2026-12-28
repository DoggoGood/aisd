package com.doggogood.io;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvReaderTest {
    @TempDir 
    Path dir;

    private CsvReader reader(String content) throws IOException {
        Path f = dir.resolve("test.csv");
        Files.writeString(f, content);
        return new CsvReader(f.toFile());
    }


    /**
     * @throws IOException
     */
    @Test
    void should_ReadLinesOneByOne() throws IOException {
        // Given
        CsvReader r = reader("a;b;c\n1;2;3\n");
        
        // Then
        assertTrue(r.next());
        assertEquals("a", r.field(0));
        assertEquals(3, r.numOfFields);
        assertTrue(r.next());
        assertEquals("1", r.field(0));
        assertFalse(r.next());
    }
}
