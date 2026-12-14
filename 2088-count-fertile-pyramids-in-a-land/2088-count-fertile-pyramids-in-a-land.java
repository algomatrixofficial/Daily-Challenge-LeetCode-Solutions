class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }

    int count(int[][] grid, boolean upward) {
        int m = grid.length, n = grid[0].length, total = 0;
        int[] prev = new int[n];
        for (int step = 0; step < m; step++) {
            int i = upward ? m - 1 - step : step;
            int[] cur = new int[n];
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;
                if (step == 0 || j == 0 || j == n - 1) {
                    cur[j] = 1;
                } else {
                    cur[j] = 1 + Math.min(prev[j], Math.min(prev[j - 1], prev[j + 1]));
                }
                total += cur[j] - 1;
            }
            prev = cur;
        }
        return total;
    }
}