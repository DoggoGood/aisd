package pl.edu.pw.ee.aisd2026zex8.rabinkarp;

import pl.edu.pw.ee.aisd2026zex8.rabinkarp.RabinKarp;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.edu.pw.ee.aisd2026zex8.services.Searcher;

public class RabinKarpTest {

    private Searcher searcher;

    @BeforeEach
    public void setup() {
        searcher = new RabinKarp();
    }

    @Test
    public void should_ThrowException_WhenInputTextIsNull() {
        // given
        String text = null;
        String pattern = "uniportant";

        // when
        Throwable thrown = catchThrowable(() -> searcher.find(text, pattern));

        // then
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Input text cannot be null!");
    }

    @Test
    public void should_ThrowException_WhenPatternIsNull() {
        // given
        String text = "uniportant";
        String pattern = null;

        // when
        Throwable thrown = catchThrowable(() -> searcher.find(text, pattern));

        // then
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("The pattern (searched for) cannot be null!");
    }

    @Test
    public void should_FindEmptyResult_WhenPatternIsEmpty() {
        // given
        String text = "unimportant";
        String pattern = "";

        // when
        int[] result = searcher.find(text, pattern);

        // then
        assertThat(result)
                .isEmpty();
    }

    @Test
    public void should_FindSingleResult_WhenPatternIsPrefixOfText() {
        // given
        String text = "Ala ma kota?";
        String pattern = "Ala";

        // when
        int[] result = searcher.find(text, pattern);

        // then
        int[] expected = {0};

        assertThat(result)
                .containsExactly(expected);
    }

    @Test
    public void should_FindSinglResult_WhenPatternIsSuffixOfText() {
        // given
        String text = "Ola ma psa?";
        String pattern = "psa?";

        // when
        int[] result = searcher.find(text, pattern);

        // then
        int[] expected = {7};

        assertThat(result)
                .containsExactly(expected);
    }

    @Test
    public void should_FindSingleResult_WhenPatternIsEqualToText() {
        // given
        String text = "idempotent";
        String pattern = "idempotent";

        // when
        int[] result = searcher.find(text, pattern);

        // then
        int[] expected = {0};

        assertThat(result)
                .containsExactly(expected);
    }

    @Test
    public void should_FindSingleResult_WhenPatternIsInsideText() {
        // given
        String text = "Ciekawe, czy w górach lodowych...";
        String pattern = "w górach";

        // when
        int[] result = searcher.find(text, pattern);

        // then
        int[] expected = {13};

        assertThat(result)
                .containsExactly(expected);
    }

    @Test
    public void should_FindManyResults_WhenPatternIsInsideText() {
        // given
        String text = """
                      Ciekawe, czy w górach lodowych
                      W schroniskach lodowe są szybki
                      Czy w górach lodowych lodowe góralki
                      Lodowe sprzedają oscypki""";

        String pattern = "lodowe";

        // when
        int[] result = searcher.find(text, pattern);

        // then
        int[] expected = {46, 85};

        assertThat(result)
                .containsExactly(expected);
    }

    @Test
    public void should_ReturnEmptyResult_WhenExistOnlyPrefixOfPattern() {
        // given
        String text = "kardiogram";
        String pattern = "gramy";

        // when
        int[] result = searcher.find(text, pattern);

        // then
        assertThat(result)
                .isEmpty();
    }

    @Test
    public void should_ReturnEmptyResult_WhenExistOnlySuffixOfPattern() {
        // given
        String text = "tawerna";
        String pattern = "staw";

        // when
        int[] result = searcher.find(text, pattern);

        // then
        assertThat(result)
                .isEmpty();
    }
}
