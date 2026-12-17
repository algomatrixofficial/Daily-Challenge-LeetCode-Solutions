class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n], right = new int[n];
        for (int i = 0; i < n; i++) {
            if (i < 2) left[i] = i + 1;
            else left[i] = nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2] ? left[i - 1] + 1 : 2;
        }
        for (int i = n - 1; i >= 0; i--) {
            if (i > n - 3) right[i] = n - i;
            else right[i] = nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1] ? right[i + 1] + 1 : 2;
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            if (i > 0) ans = Math.max(ans, left[i - 1] + 1);
            if (i < n - 1) ans = Math.max(ans, right[i + 1] + 1);
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 != 0) continue;
                int d = gap / 2;
                int lenL = (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                int lenR = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, lenL + 1 + lenR);
            }
        }
        return Math.min(ans, n);
    }
}