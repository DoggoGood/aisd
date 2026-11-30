package pl.edu.pw.ee.aisd2026zex8.naivesearch;

import java.util.ArrayList;
import java.util.List;
import static java.util.Objects.isNull;
import pl.edu.pw.ee.aisd2026zex8.services.Searcher;

public class NaiveSearch implements Searcher {

    @Override
    public int[] find(String text, String pattern) {
        validateInput(text, pattern);

        List<Integer> startIndices = findAllPatternMatcher(text, pattern);

        int[] result = toArray(startIndices);

        return result;
    }

    private void validateInput(String text, String pattern) {
        if (isNull(text)) {
            throw new IllegalArgumentException("Input text cannot be null!");
        }

        if (isNull(pattern)) {
            throw new IllegalArgumentException("The pattern (searched for) cannot be null!");
        }
    }

    private List<Integer> findAllPatternMatcher(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        List<Integer> startIndices = new ArrayList<>();

        boolean matched;

        for (int shift = 0; shift <= n - m; shift++) {
            matched = isMatched(text, pattern, shift);

            if (matched) {
                startIndices.add(shift);
            }
        }

        return startIndices;
    }

    private boolean isMatched(String text, String pattern, int shift) {
        int m = pattern.length();

        boolean matched = (m > 0);

        for (int i = 0; i < m; i++) {

            if (text.charAt(shift + i) != pattern.charAt(i)) {
                matched = false;
                break;
            }
        }

        return matched;
    }

    private int[] toArray(List<Integer> nums) {
        return nums.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }

}
