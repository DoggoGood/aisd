package pl.edu.pw.ee.aisd2026zex6.matrixchainorder;

public class MatrixChainOrderExtendedResult extends MatrixChainOrderResult {

    private final int[][] solutions;

    public MatrixChainOrderExtendedResult(int minMultiplyCost, int[][] solutions) {
        super(minMultiplyCost);
        this.solutions = solutions;
    }

    public String reconstructOptimalSolutions() {
        int numberOfMatrices = solutions[0].length - 1;

        if (numberOfMatrices == 1) {
            return "M1";
        }

        return reconstructOptimalSolutions(1, numberOfMatrices);
    }

    private String reconstructOptimalSolutions(int startIndex, int endIndex) {
        if (startIndex == endIndex) {
            return "M" + startIndex;
        }

        int pivotIndex = solutions[startIndex][endIndex];
        String leftSolution = reconstructOptimalSolutions(startIndex, pivotIndex);
        String rightSolution = reconstructOptimalSolutions(pivotIndex + 1, endIndex);

        return "(" + leftSolution + "*" + rightSolution + ")";
    }

}
