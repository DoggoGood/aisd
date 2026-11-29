package pl.edu.pw.ee.aisd2026zex7.graphsearch.dfs;

import pl.edu.pw.ee.aisd2026zex7.graphsearch.common.MazeTxtWayOutSearcher;

import java.util.ArrayDeque;
import java.util.Deque;


public class DfsMazeTxtWayOutSearcher extends MazeTxtWayOutSearcher {

    private static final int dx[] = {1, -1, 0, 0};
    private static final int dy[] = {0, 0, 1, -1};

    @Override
    protected int findWayOutOfMaze(int[][] maze, int startX, int startY) {
        int rows = maze.length;
        int cols = maze[0].length;

        boolean vis[][] = new boolean[rows][cols];
        Deque<int[]> stack = new ArrayDeque<>();

        stack.push(new int[]{startX, startY, 1});

        while (!stack.isEmpty()) {
            int[] curr = stack.pop();
            int x = curr[0];
            int y = curr[1];
            int len = curr[2];

            if (vis[y][x]) {
                continue;
            }
            vis[y][x] = true;

            if ((x != startX || y != startY) && isOnBorder(x, y, rows, cols)) {
                return len;
            }
            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                if (nx >= 0 && ny >= 0 && nx < cols && ny < rows && !vis[ny][nx] && maze[ny][nx] == 0) {
                    stack.push(new int[]{nx, ny, len+1});
                }
            }
        }
        return -1;
    }

    private boolean isOnBorder(int x, int y, int rows, int cols) {
        return x == 0 || y == 0 || x == cols - 1 || y == rows - 1;
    }

}
