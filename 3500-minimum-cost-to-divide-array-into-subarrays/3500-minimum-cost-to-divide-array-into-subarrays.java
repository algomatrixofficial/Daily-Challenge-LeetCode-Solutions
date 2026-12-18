class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pn = new long[n + 1];
        long[] pc = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        for (int r = 1; r <= n; r++) {
            long best = Long.MAX_VALUE;
            for (int l = 0; l < r; l++) {
                long v = dp[l] + pn[r] * (pc[r] - pc[l]) + (long) k * (pc[n] - pc[l]);
                best = Math.min(best, v);
            }
            dp[r] = best;
        }
        return dp[n];
    }
}