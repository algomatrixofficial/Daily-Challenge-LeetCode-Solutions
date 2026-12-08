class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) total += x;
        long pre = 0, min = Long.MAX_VALUE;
        int idx = 0;
        for (int i = 0; i < n; i++) {
            pre += nums[i];
            long left = pre / (i + 1);
            long right = i == n - 1 ? 0 : (total - pre) / (n - i - 1);
            long diff = Math.abs(left - right);
            if (diff < min) {
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}