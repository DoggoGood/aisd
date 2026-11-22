package pl.edu.pw.ee.aisd2026zex6.matrixchainorder;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class MatrixChainOrderExtendedResultTest {

    @Test
    void should_ReconstructOptimalSolutions() {
        int[] matrixSizes = {30, 35, 15, 5, 10, 20, 25};
        MatrixChainOrderBottomUp matrixChain = new MatrixChainOrderBottomUp();

        MatrixChainOrderExtendedResult result =
                matrixChain.findOptimalOrder(matrixSizes);

        String solution = result.reconstructOptimalSolutions();
        System.out.println("Rozwiazanie: " + solution);

        assertThat(solution).isNotBlank();
    }
}
