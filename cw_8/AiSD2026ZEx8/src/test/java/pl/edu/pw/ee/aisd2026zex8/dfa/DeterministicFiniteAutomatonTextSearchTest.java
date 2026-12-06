package pl.edu.pw.ee.aisd2026zex8.dfa;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DeterministicFiniteAutomatonTextSearchTest {
    private static final String TEXT = "xyzabcxyzabcabcxyzabcxyzaaaaab";

    @Test
    public void should_ThrowException_When_PatternIsNull() {
        // given
        String pattern = null;

        // when & then
        assertThrows(IllegalArgumentException.class,
                () -> new DeterministicFiniteAutomatonTextSearch(pattern));
    }

    @Test
    public void should_ThrowException_When_PatternIsEmpty() {
        // given
        String pattern = "";

        // when & then
        assertThrows(IllegalArgumentException.class,
                () -> new DeterministicFiniteAutomatonTextSearch(pattern));
    }

    @Test
    public void should_FindPatternAtBeginning_When_PatternStartsText() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("xyz");

        // when
        int result = dfa.findFirst(new StringReader(TEXT));

        // then
        assertEquals(0, result);
    }

    @Test
    public void should_FindAllOccurrences_When_PatternStartsText() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("xyz");

        // when
        int[] results = dfa.findAll(new StringReader(TEXT));

        // then
        assertArrayEquals(new int[] { 0, 6, 15, 21 }, results);
    }

    @Test
    public void should_FindPatternAtEnd_When_PatternEndsText() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("aab");

        // when
        int result = dfa.findFirst(new StringReader(TEXT));

        // then
        assertEquals(27, result);
    }

    @Test
    public void should_FindSingleOccurrence_When_PatternEndsText() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("aab");

        // when
        int[] results = dfa.findAll(new StringReader(TEXT));

        // then
        assertArrayEquals(new int[] { 27 }, results);
    }

    @Test
    public void should_FindPattern_When_PatternIsWholeText() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch(TEXT);

        // when
        int first = dfa.findFirst(new StringReader(TEXT));
        int[] all = dfa.findAll(new StringReader(TEXT));

        // then
        assertEquals(0, first);
        assertArrayEquals(new int[] { 0 }, all);
    }

    @Test
    public void should_FindAllOccurrences_When_PatternIsSingleCharacter() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("c");

        // when
        int[] results = dfa.findAll(new StringReader(TEXT));

        // then
        assertArrayEquals(new int[] { 5, 11, 14, 20 }, results);
    }

    @Test
    public void should_FindFirstOccurrence_When_PatternIsSingleCharacter() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("c");

        // when
        int result = dfa.findFirst(new StringReader(TEXT));

        // then
        assertEquals(5, result);
    }

    @Test
    public void should_FindOverlappingOccurrences_When_OccurrencesOverlap() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("aa");

        // when
        int[] results = dfa.findAll(new StringReader(TEXT));

        // then
        assertArrayEquals(new int[] { 24, 25, 26, 27 }, results);
    }

    @Test
    public void should_FindOverlappingOccurrences_When_PatternHasRepeatingPrefix() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abab");

        // when
        int[] results = dfa.findAll(new StringReader("abababab"));

        // then
        assertArrayEquals(new int[] { 0, 2, 4 }, results);
    }


    @Test
    public void should_FindPattern_When_FalseStartsPrecedeMatch() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abcabc");

        // when
        int result = dfa.findFirst(new StringReader(TEXT));

        // then
        assertEquals(9, result);
    }

    @Test
    public void should_SkipPartialMatches_When_PatternIsLongerThanRepeatedPart() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abcx");

        // when
        int[] results = dfa.findAll(new StringReader(TEXT));

        // then
        assertArrayEquals(new int[] { 3, 12, 18 }, results);
    }

    @Test
    public void should_FindPattern_When_PrefixRepeatsBeforeMatch() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("aaaaab");

        // when
        int result = dfa.findFirst(new StringReader(TEXT));

        // then
        assertEquals(24, result);
    }

    @Test
    public void should_ReturnNegativeOne_When_PatternIsLongerThanText() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abcd");

        // when
        int result = dfa.findFirst(new StringReader("abc"));

        // then
        assertEquals(-1, result);
    }

    @Test
    public void should_ReturnNegativeOne_When_PatternCharacterIsNotInText() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("q");

        // when
        int result = dfa.findFirst(new StringReader(TEXT));

        // then
        assertEquals(-1, result);
    }

    @Test
    public void should_ReturnNegativeOne_When_CaseDiffers() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("ABC");

        // when
        int result = dfa.findFirst(new StringReader(TEXT));

        // then
        assertEquals(-1, result);
    }

    @Test
    public void should_ReturnNegativeOne_When_TextIsEmpty() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abc");

        // when
        int result = dfa.findFirst(new StringReader(""));

        // then
        assertEquals(-1, result);
    }

    @Test
    public void should_ReturnEmptyArray_When_TextIsEmpty() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abc");

        // when
        int[] results = dfa.findAll(new StringReader(""));

        // then
        assertEquals(0, results.length);
    }

    @Test
    public void should_FindPattern_When_PatternContainsWhitespaceAndNewline() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("a b\nc");

        // when
        int result = dfa.findFirst(new StringReader("xxa b\ncxx"));

        // then
        assertEquals(2, result);
    }

    @Test
    public void should_ReturnFirstElementOfFindAll_When_FindFirstIsCalled() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abc");

        // when
        int first = dfa.findFirst(new StringReader(TEXT));
        int[] all = dfa.findAll(new StringReader(TEXT));

        // then
        assertEquals(all[0], first);
    }

    @Test
    public void should_GiveCorrectResults_When_SameAutomatonIsUsedManyTimes() throws IOException {
        // given
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("ab");

        // when
        int first = dfa.findFirst(new StringReader("xab"));
        int second = dfa.findFirst(new StringReader("ab"));
        int[] all = dfa.findAll(new StringReader("abab"));

        // then
        assertEquals(1, first);
        assertEquals(0, second);
        assertArrayEquals(new int[] { 0, 2 }, all);
    }

    @Test
    public void should_FindAllOccurrences_When_InputIsFileReader() throws IOException {
        // given
        Path file = Path.of("src/test/resources/data/dfa_text.txt");
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abc");

        // when
        int[] results;
        try (Reader reader = new FileReader(file.toFile())) {
            results = dfa.findAll(reader);
        }

        // then
        assertArrayEquals(new int[] { 3, 9, 12, 18 }, results);
    }
}
