package pl.edu.pw.ee.aisd2026zex6.lcs;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class LongestCommonSubsequenceTest {

    @Test
    void should_FindLongestCommonSubsequence() {
        LongestCommonSubsequence lcs = new LongestCommonSubsequence();

        String result = lcs.findLcs("ABCBDAB", "BDCABA");

        assertThat(result).isIn("BCBA", "BDAB", "BCAB");
    }
}
