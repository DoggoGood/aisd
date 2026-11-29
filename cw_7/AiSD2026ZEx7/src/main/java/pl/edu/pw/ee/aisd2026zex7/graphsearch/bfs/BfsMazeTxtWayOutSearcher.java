package pl.edu.pw.ee.aisd2026zex7.graphsearch.bfs;

import pl.edu.pw.ee.aisd2026zex7.graphsearch.common.MazeTxtWayOutSearcher;

import java.util.ArrayDeque;
import java.util.Deque;

public class BfsMazeTxtWayOutSearcher extends MazeTxtWayOutSearcher {

    private static final int dx[] = {-1, 1, 0, 0};
    private static final int dy[] = {0, 0, -1, 1};

    @Override
    protected int findWayOutOfMaze(int[][] maze, int startX, int startY) {
        int rows = maze.length;
        int cols = maze[0].length;

        int dist[][] = new int[rows][cols];
        Deque<int[]> q = new ArrayDeque<>();
        dist[startY][startX] = 1;
        q.add(new int[]{startX, startY});
        while (!q.isEmpty()) {
            int[] curr = q.removeFirst();
            int x = curr[0];
            int y = curr[1];
            if ((x != startX || y != startY) && isOnBorder(x, y, rows, cols)) {
                return dist[y][x];
            }
            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                if (nx >= 0 && ny >= 0 && nx < cols && ny < rows && dist[ny][nx] == 0 && maze[ny][nx] == 0) {
                    q.add(new int[]{nx, ny});
                    dist[ny][nx] = dist[y][x] + 1;
                }
            }
        }
        return -1;
    }

    private boolean isOnBorder(int x, int y, int rows, int cols) {
        return x == 0 || y == 0 || x == cols - 1 || y == rows - 1;
    }

}
