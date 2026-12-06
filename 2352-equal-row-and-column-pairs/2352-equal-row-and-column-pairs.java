class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        Map<String, Integer> rows = new HashMap<>();
        for (int[] row : grid) {
            String key = Arrays.toString(row);
            rows.put(key, rows.getOrDefault(key, 0) + 1);
        }
        int count = 0;
        for (int j = 0; j < n; j++) {
            int[] col = new int[n];
            for (int i = 0; i < n; i++) col[i] = grid[i][j];
            count += rows.getOrDefault(Arrays.toString(col), 0);
        }
        return count;
    }
}