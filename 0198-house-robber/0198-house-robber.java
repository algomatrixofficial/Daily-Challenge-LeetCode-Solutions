class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 0) {
            return 0;
        }

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return f(n - 1, nums, dp);
    }

    public int f(int ind, int[] nums, int[] dp) {
        if (ind == 0) {
            return nums[0];
        }

        if (ind < 0) {
            return 0;
        }

        if (dp[ind] != -1) {
            return dp[ind];
        }

        int pick = nums[ind] + f(ind - 2, nums, dp);
        int notPick = 0 + f(ind - 1, nums, dp);

        return dp[ind] = Math.max(pick, notPick);
    }
}