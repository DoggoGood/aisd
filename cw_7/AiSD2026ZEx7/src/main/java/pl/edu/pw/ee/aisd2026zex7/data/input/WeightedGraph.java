package pl.edu.pw.ee.aisd2026zex7.data.input;

public interface WeightedGraph extends Graph {

    int getWeight(int srcId, int destId);
}
