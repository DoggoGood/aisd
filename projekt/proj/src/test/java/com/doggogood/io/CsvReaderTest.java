package com.doggogood.io;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    void should_ReadLastLine_WhenNoNewLineAtEnd() throws IOException {
        // Given
        CsvReader r = reader("a;b");

        // Then
        assertTrue(r.next());
        assertEquals("a", r.field(0));
        assertEquals("b", r.field(1));
        assertEquals(2, r.numOfFields);
        assertFalse(r.next());
    }

    @Test
    void should_KeepEmptyFields() throws IOException {
        // Given
        CsvReader r = reader("a;;b\n");

        // Then
        assertTrue(r.next());
        assertEquals("a", r.field(0));
        assertEquals("", r.field(1));
        assertEquals("b", r.field(2));
        assertEquals(3, r.numOfFields);
        assertFalse(r.next());
    }

    @Test
    void should_RemoveCarriageReturn() throws IOException {
        // Given
        CsvReader r = reader("a;b\r\n1;2\r\n");

        // Then
        assertTrue(r.next());
        assertEquals("a", r.field(0));
        assertEquals("b", r.field(1));
        assertEquals(2, r.numOfFields);
        assertTrue(r.next());
        assertEquals("1", r.field(0));
        assertEquals("2", r.field(1));
        assertEquals(2, r.numOfFields);
        assertFalse(r.next());
    }

    @Test
    void should_KeepNewLineInsideQuotes() throws IOException {
        // Given
        CsvReader r = reader("\"a\nb\";c\nd;e\n");

        // Then
        assertTrue(r.next());
        assertEquals("a\nb", r.field(0));
        assertEquals("c", r.field(1));
        assertEquals(2, r.numOfFields);
        assertTrue(r.next());
        assertEquals("d", r.field(0));
        assertEquals("e", r.field(1));
        assertEquals(2, r.numOfFields);
        assertFalse(r.next());
    }

    @Test
    void should_RemoveQuotes() throws IOException {
        // Given
        CsvReader r = reader("\"a\";\"b\"\n");

        // Then
        assertTrue(r.next());
        assertEquals("a", r.field(0));
        assertEquals("b", r.field(1));
        assertEquals(2, r.numOfFields);
        assertFalse(r.next());
    }

    @Test
    void should_KeepSemicolonsInsideQuotes() throws IOException {
        // Given
        CsvReader r = reader("\"a;b\";\"c\"\n");

        // Then
        assertTrue(r.next());
        assertEquals("a;b", r.field(0));
        assertEquals("c", r.field(1));
        assertEquals(2, r.numOfFields);
        assertFalse(r.next());
    }

    @Test
    void should_ReadEmptyQuotedField() throws IOException {
        // Given
        CsvReader r = reader("\"\";a\n");

        // Then
        assertTrue(r.next());
        assertEquals("", r.field(0));
        assertEquals("a", r.field(1));
        assertEquals(2, r.numOfFields);
        assertFalse(r.next());
    }

    @Test
    void should_ReadMixedQuotedAndUnquoted() throws IOException {
        // Given
        CsvReader r = reader("a;\"b\";c\n");

        // Then
        assertTrue(r.next());
        assertEquals("a", r.field(0));
        assertEquals("b", r.field(1));
        assertEquals("c", r.field(2));
        assertEquals(3, r.numOfFields);
        assertFalse(r.next());
    }

    @Test
    void should_ReadDecimals() throws IOException {
        // Given
        CsvReader r = reader("21.37;67.42\n");

        // Then
        assertTrue(r.next());
        assertEquals(2137, r.decimal(0, 2));
        assertEquals(67420, r.decimal(1, 3));
        assertFalse(r.next());
    }

    @Test
    void should_ThrowException_WhenFieldIsEmpty() throws IOException {
        // Given
        CsvReader r = reader(";;\n");

        // Then
        assertTrue(r.next());
        assertThrows(NumberFormatException.class, () -> r.decimal(0, 2));
        assertFalse(r.next());
    }

    @Test
    void should_ThrowException_WhenFieldIsNotANumber() throws IOException {
        // Given
        CsvReader r = reader("abc\n");

        // Then
        assertTrue(r.next());
        assertThrows(NumberFormatException.class, () -> r.decimal(0, 2));
        assertFalse(r.next());
    }
}
