class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][3];

        for (int i = 0; i < n; i++) {
            dp[i][0] = -1;
            dp[i][1] = -1;
            dp[i][2] = -1;
        }

        return solve(prices, 0, 0, dp);
    }

    public int solve(int[] prices, int index, int state, int[][] dp) {
        if (index == prices.length) {
            return 0;
        }

        if (dp[index][state] != -1) {
            return dp[index][state];
        }

        int ans;

        if (state == 0) {
            int buy = -prices[index] + solve(prices, index + 1, 1, dp);
            int skip = solve(prices, index + 1, 0, dp);
            ans = Math.max(buy, skip);
        } else if (state == 1) {
            int sell = prices[index] + solve(prices, index + 1, 2, dp);
            int skip = solve(prices, index + 1, 1, dp);
            ans = Math.max(sell, skip);
        } else {
            ans = 0;
        }

        return dp[index][state] = ans;
    }
}