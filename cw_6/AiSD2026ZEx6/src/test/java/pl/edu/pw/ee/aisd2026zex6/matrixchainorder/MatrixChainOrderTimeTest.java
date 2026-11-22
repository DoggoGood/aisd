package pl.edu.pw.ee.aisd2026zex6.matrixchainorder;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class MatrixChainOrderTimeTest {

    private static final double TIME_LIMIT_SECONDS = 20.0;

    @Test
    void should_FindMaximumMatrixCountForTopDownImplementation() {
        MatrixChainOrder matrixChain = new MatrixChainOrderTopDown();

        int upperBound = 100;
        double upperTime;

        do {
            upperTime = measureTime(matrixChain, upperBound);
            if (upperTime < TIME_LIMIT_SECONDS) {
                upperBound *= 2;
            }
        } while (upperTime < TIME_LIMIT_SECONDS);

        int lowerBound = upperBound / 2;
        int maximumN = lowerBound;

        while (lowerBound <= upperBound) {
            int middle = lowerBound + (upperBound - lowerBound) / 2;
            double middleTime = measureTime(matrixChain, middle);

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

    private double measureTime(MatrixChainOrder matrixChain, int numberOfMatrices) {
        int[] matrixSizes = new int[numberOfMatrices + 1];
        Arrays.fill(matrixSizes, 10);

        long start = System.nanoTime();
        matrixChain.findOptimalOrder(matrixSizes);
        long end = System.nanoTime();

        double seconds = (end - start) / 1_000_000_000.0;
        System.out.printf("N=%d, czas=%.4f s%n", numberOfMatrices, seconds);

        return seconds;
    }
}
