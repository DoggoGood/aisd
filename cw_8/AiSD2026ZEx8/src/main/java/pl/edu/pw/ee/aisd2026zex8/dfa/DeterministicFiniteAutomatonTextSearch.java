package pl.edu.pw.ee.aisd2026zex8.dfa;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import static java.lang.Integer.min;
import static java.lang.String.format;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static java.util.Objects.isNull;
import static java.util.logging.Level.SEVERE;
import java.util.logging.Logger;
import static java.util.stream.Collectors.toList;

public class DeterministicFiniteAutomatonTextSearch {

    private static final Logger LOG = Logger.getLogger(DeterministicFiniteAutomatonTextSearch.class.getName());

    private class Key {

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
            if (isNull(other)) {
                return false;
            }
            if (!(other instanceof Key)) {
                return false;
            }

            Key otherKey = (Key) other;

            return state == otherKey.state
                    && sign == otherKey.sign;
        }

    }

    private final String pattern;
    private final String pathToFile;
    private Map<Key, Integer> transMap;

    public DeterministicFiniteAutomatonTextSearch(String pattern, String pathToFile) {
        validateInput(pattern);

        this.pattern = pattern;
        this.pathToFile = pathToFile;
        buildTransitionMatrix();
    }

    public int findFirst() {
        int acceptedState = pattern.length();
        int result = -1;

        Integer state = 0;
        int sign;
        int i = 0;

        try (FileReader fReader = new FileReader(pathToFile); BufferedReader reader = new BufferedReader(fReader)) {

            while ((sign = reader.read()) != - 1) {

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

        } catch (FileNotFoundException e) {
            LOG.log(SEVERE, format("Not found file in path [pathToFile: %s].", pathToFile), e);

        } catch (IOException e) {
            LOG.log(SEVERE, format("Something goes wrong during reading file [pathToFile: %s]", pathToFile), e);
        }

        return result;
    }

    public int[] findAll() {
        throw new RuntimeException("Not implemented yet! TODO!");
    }

    private void validateInput(String txt) {
        if (txt == null) {
            throw new IllegalArgumentException("Input text cannot be null!");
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
