package pl.edu.pw.ee.aisd2026zex6.rodcuttingproblem;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class RodCutterTimeTest {

    private static final double TIME_LIMIT_SECONDS = 20.0;

    @Test
    void should_FindMaximumRodLengthForBottomUpImplementation() {
        RodCutter rodCutter = new RodCutterBottomUp();

        rodCutter.cutRod(new int[100], 100);

        int upperBound = 2;
        double upperTime;

        do {
            upperTime = measureTime(rodCutter, upperBound);
            if (upperTime < TIME_LIMIT_SECONDS) {
                upperBound *= 2;
            }
        } while (upperTime < TIME_LIMIT_SECONDS);

        int lowerBound = upperBound / 2;
        int maximumN = lowerBound;

        while (lowerBound <= upperBound) {
            int middle = lowerBound + (upperBound - lowerBound) / 2;
            double middleTime = measureTime(rodCutter, middle);

            if (Math.abs(middleTime - 20.0) <= 1.0) {
                maximumN = middle;
                break;
            }

            if (middleTime < TIME_LIMIT_SECONDS) {
                maximumN = middle;
                lowerBound = middle + 1;
            } else {
                upperBound = middle - 1;
            }
        }

        System.out.println("Wielkosc problemu N (czas bliski 20 s +- 1 s): " + maximumN);
    }

    private double measureTime(RodCutter rodCutter, int rodLength) {
        int[] prices = new int[rodLength];
        Arrays.fill(prices, 10);

        long start = System.nanoTime();
        rodCutter.cutRod(prices, rodLength);
        long end = System.nanoTime();

        double seconds = (end - start) / 1_000_000_000.0;
        System.out.printf("N=%d, czas=%.4f s%n", rodLength, seconds);

        return seconds;
    }
}
