package pl.edu.pw.ee.aisd2026zex8.naivesearch;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import static java.lang.String.format;
import java.util.ArrayList;
import java.util.List;
import static java.util.Objects.isNull;
import java.util.logging.Level;
import static java.util.logging.Level.SEVERE;
import java.util.logging.Logger;

public class NaiveSearchFile {

    private static final Logger LOG = Logger.getLogger(NaiveSearchFile.class.getName());

    private String pathToFile;

    public NaiveSearchFile(String pathToFile) {
        validateInput(pathToFile);
        this.pathToFile = pathToFile;
    }

    public int[] find(String pattern) {
        validatePattern(pattern);

        List<Integer> startIndices = findAllPatternMatcher(pattern);

        int[] result = toArray(startIndices);

        return result;
    }

    private void validateInput(String pathToFile) {
        if (isNull(pathToFile)) {
            throw new IllegalArgumentException("Path to file cannot be null!");
        }
    }

    private void validatePattern(String pattern) {
        if (isNull(pattern)) {
            throw new IllegalArgumentException("The pattern (searched for) cannot be null!");
        }
    }

    private List<Integer> findAllPatternMatcher(String pattern) {
        int n = countFileLength();
        int m = pattern.length();

        FileReader fReader = null;
        BufferedReader reader = preapareFileReader(fReader);
        String text = prepareText(reader, m);

        List<Integer> startIndices = new ArrayList<>();

        boolean matched;

        for (int shift = 0; shift <= n - m; shift++) {
            matched = isMatched(text, pattern, shift);

            if (matched) {
                startIndices.add(shift);
            }

            text = singleTextShift(reader, text);
        }

        return startIndices;
    }

    private int countFileLength() {
        int counter = 0;

        try (FileReader fReader = new FileReader(pathToFile); BufferedReader reader = new BufferedReader(fReader)) {

            while (reader.read() != -1) {
                counter++;
            }

        } catch (FileNotFoundException e) {
            LOG.log(SEVERE, format("Not found file in path [pathToFile: %s]!", pathToFile), e);

        } catch (IOException e) {
            LOG.log(SEVERE, format("Something goes wrong during reading file [pathToFile: %s]!", pathToFile), e);
        }

        return counter;
    }

    private BufferedReader preapareFileReader(FileReader fReader) {
        BufferedReader reader = null;
        try {
            fReader = new FileReader(pathToFile);
            reader = new BufferedReader(fReader);

        } catch (FileNotFoundException e) {
            LOG.log(Level.SEVERE, "Not found file for reader in path [pathToFile: %s]!", e);
        }

        return reader;
    }

    private String prepareText(BufferedReader reader, int patternLen) {
        StringBuilder text = new StringBuilder(patternLen);

        try {
            for (int i = 0; i < patternLen; i++) {
                text.append((char) reader.read());
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Error while preparing text!", e);
        }

        return text.toString();
    }

    private String singleTextShift(BufferedReader reader, String text) {
        int shift = 1;
        text = text.substring(shift);

        try {
            for (int i = 0; i < shift; i++) {

                text += (char) reader.read();
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Error while shifting text!", e);
        }

        return text;
    }

    private boolean isMatched(String text, String pattern, int shift) {
        int m = pattern.length();

        boolean matched = (m > 0);

        for (int i = 0; i < m; i++) {

            if (text.charAt(i) != pattern.charAt(i)) {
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
