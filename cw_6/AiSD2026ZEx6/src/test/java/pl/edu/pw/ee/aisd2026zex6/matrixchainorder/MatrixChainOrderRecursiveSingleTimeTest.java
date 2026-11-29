package pl.edu.pw.ee.aisd2026zex6.matrixchainorder;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class MatrixChainOrderRecursiveSingleTimeTest {

    private static final int NUMBER_OF_MATRICES = 23;

    @Test
    void should_MeasureRecursiveImplementationOnce() {
        int[] matrixSizes = new int[NUMBER_OF_MATRICES + 1];
        Arrays.fill(matrixSizes, 10);
        MatrixChainOrder matrixChain = new MatrixChainOrderRecursive();

        long start = System.nanoTime();
        MatrixChainOrderResult result = matrixChain.findOptimalOrder(matrixSizes);
        long elapsed = System.nanoTime() - start;

        double seconds = elapsed / 1_000_000_000.0;
        System.out.printf(
                "N=%d, czas=%.6f s, koszt=%d%n",
                NUMBER_OF_MATRICES,
                seconds,
                result.getMinMultiplyCost());
    }
}
