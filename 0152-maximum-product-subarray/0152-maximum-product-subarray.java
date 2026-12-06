class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0], min = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int n = nums[i];
            if (n < 0) {
                int t = max;
                max = min;
                min = t;
            }
            max = Math.max(n, max * n);
            min = Math.min(n, min * n);
            best = Math.max(best, max);
        }
        return best;
    }
}