package pl.edu.pw.ee.aisd2026zex6.rodcuttingproblem;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class RodCutterStackOverflowTest {

    private static final int N = 6380;

    @Test
    void should_TestSingleRodLengthForTopDownImplementation() {
        RodCutter rodCutter = new RodCutterTopDown();
        int[] prices = new int[N];
        Arrays.fill(prices, 10);

        rodCutter.cutRod(prices, N);

        System.out.println("Wynik dla N=" + N + ": OK");
    }
}
