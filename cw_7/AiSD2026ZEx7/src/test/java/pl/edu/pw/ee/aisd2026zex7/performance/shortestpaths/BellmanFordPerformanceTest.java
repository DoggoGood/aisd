package pl.edu.pw.ee.aisd2026zex7.performance.shortestpaths;

import pl.edu.pw.ee.aisd2026zex7.shortestpaths.singlesource.bellmanford.BellmanFord;

public class BellmanFordPerformanceTest extends ShortestPathsPerformanceTest {

    public BellmanFordPerformanceTest() {
        super(new BellmanFord());
    }

}
