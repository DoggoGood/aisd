package pl.edu.pw.ee.aisd2026zex8.naivesearch;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class NaiveSearchFileTest {

    @Test
    public void should_CorrectlyPass_WhenPatternAtTheEof() {
        // given        
        String pathToFile = "src/test/resources/data/pattern_small_eof.txt";
        String pattern = "abc";

        // when
        NaiveSearchFile searcher = new NaiveSearchFile(pathToFile);
        int[] results = searcher.find(pattern);

        // then
        int[] expected = {7};
        assertThat(results).containsExactly(expected);
    }

}
