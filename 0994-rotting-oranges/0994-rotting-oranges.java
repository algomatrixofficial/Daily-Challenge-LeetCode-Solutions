import java.util.*;

class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0, time = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) q.offer(new int[]{i, j});
                else if (grid[i][j] == 1) fresh++;
            }
        }
        int[][] d = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();
            time++;
            for (int s = 0; s < size; s++) {
                int[] cur = q.poll();
                for (int[] dir : d) {
                    int x = cur[0] + dir[0];
                    int y = cur[1] + dir[1];
                    if (x>=0 && y>=0 && x<m && y<n && grid[x][y]==1) {
                        grid[x][y] = 2;
                        fresh--;
                        q.offer(new int[]{x,y});
                    }
                }
            }
        }
        return fresh == 0 ? time : -1;
    }
}