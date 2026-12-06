package pl.edu.pw.ee.aisd2026zex8.dfa;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

import static java.lang.Integer.min;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static java.util.Objects.isNull;

import pl.edu.pw.ee.aisd2026zex8.services.DfaSearcher;

import static java.util.stream.Collectors.toList;

public class DeterministicFiniteAutomatonTextSearch implements DfaSearcher {

    private static class Key {

        private final int state;
        private final char sign;

        public Key(int state, char sign) {
            this.state = state;
            this.sign = sign;
        }

        @Override
        public int hashCode() {
            return 31 * state + sign;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (isNull(other) || !(other instanceof Key)) {
                return false;
            }
            Key otherKey = (Key) other;

            return state == otherKey.state
                    && sign == otherKey.sign;
        }

    }

    private final String pattern;
    private Map<Key, Integer> transMap;

    public DeterministicFiniteAutomatonTextSearch(String pattern) {
        validateInput(pattern);
        this.pattern = pattern;
        buildTransitionMatrix();
    }

    @Override
    public int findFirst(Reader input) throws IOException {
        int acceptedState = pattern.length();
        int result = -1;

        Integer state = 0;
        int sign;
        int i = 0;

        BufferedReader reader = new BufferedReader(input);

        while ((sign = reader.read()) != -1) {

            state = transMap.get(new Key(state, (char) sign));
            if (state == null) {
                state = 0;
            }

            if (state == acceptedState) {
                result = i - acceptedState + 1;
                break;
            }

            i++;
        }

        return result;
    }

    @Override
    public int[] findAll(Reader input) throws IOException {
        int acceptedState = pattern.length();
        List<Integer> result = new ArrayList<>();

        Integer state = 0;
        int sign;
        int i = 0;

        BufferedReader reader = new BufferedReader(input);

        while ((sign = reader.read()) != -1) {

            state = transMap.get(new Key(state, (char) sign));
            if (state == null) {
                state = 0;
            }
            if (state == acceptedState) {
                result.add(i - acceptedState + 1);
            }
            i++;
        }

        int[] res = new int[result.size()];
        for (int j = 0; j < result.size(); j++) {
            res[j] = result.get(j);
        }

        return res;
    }

    private void validateInput(String pattern) {
        if (pattern == null) {
            throw new IllegalArgumentException("Pattern cannot be null!");
        }
        if (pattern.isEmpty()) {
            throw new IllegalArgumentException("Pattern cannot be empty!");
        }
    }

    private void buildTransitionMatrix() {
        transMap = new HashMap<>();

        int m = pattern.length();
        List<Character> alphabet = getAlphabetOfPattern();

        for (int q = 0; q <= m; q++) {
            for (char sign : alphabet) {

                int k = min(m + 1, q + 2);
                k--;

                while (k > 0 && !isSuffixOfPattern(k, q, sign)) {
                    k--;
                }
                System.out.println(String.format("sigma(%d, %c) = %d\n", q, sign, k));
                transMap.put(new Key(q, sign), k);
            }
        }
    }

    private List<Character> getAlphabetOfPattern() {
        List<Character> signs = pattern.chars()
                .distinct()
                .mapToObj(c -> (char) c)
                .collect(toList());

        return signs;
    }

    private boolean isSuffixOfPattern(int kIndex, int qIndex, char sign) {
        boolean isSuffix = false;

        if (pattern.charAt(--kIndex) == sign) {
            isSuffix = true;

            while (kIndex > 0) {
                kIndex--;
                qIndex--;

                if (pattern.charAt(kIndex) != pattern.charAt(qIndex)) {
                    isSuffix = false;
                    break;
                }
            }
        }

        return isSuffix;
    }
}
