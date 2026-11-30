package pl.edu.pw.ee.aisd2026zex8.rabinkarp;

import java.util.ArrayList;
import java.util.List;
import static java.util.Objects.isNull;
import pl.edu.pw.ee.aisd2026zex8.services.Searcher;

public class RabinKarp implements Searcher {

    private static final int DEFAULT_MOD_DIVIDER = 17;
    private static final int INIT_DICT_SIZE = 256;

    private int modDivider;
    private int dictSize;

    public RabinKarp() {
        this(DEFAULT_MOD_DIVIDER, INIT_DICT_SIZE);
    }

    public RabinKarp(int modDivider, int dictSize) {
        this.modDivider = modDivider;
        this.dictSize = dictSize;
    }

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
        int patternHash = 0;
        int textHash = 0;
        int mostImportantBase = countMostImportantBase(m);
        int prevMostImportantValue;

        List<Integer> startIndices = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            patternHash = (dictSize * patternHash + pattern.charAt(i)) % modDivider;
            textHash = (dictSize * textHash + text.charAt(i)) % modDivider;
        }

        for (int shift = 0; shift <= n - m; shift++) {

            if ((patternHash == textHash) && isMatched(text, pattern, shift)) {
                startIndices.add(shift);
            }

            if (shift < n - m) {
                prevMostImportantValue = text.charAt(shift) * mostImportantBase;
                textHash = (dictSize * (textHash - prevMostImportantValue)
                        + text.charAt(shift + m)) % modDivider;
            }

            if (textHash < 0) {
                textHash += modDivider;
            }
        }

        return startIndices;
    }

    private int countMostImportantBase(int patternLength) {
        int mostImportantBase = 1;

        for (int i = 0; i < patternLength - 1; i++) {
            mostImportantBase = (mostImportantBase * dictSize) % modDivider;
        }

        return mostImportantBase;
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
