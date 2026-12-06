
class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n + 1];

        // Build prefix sum of zeros
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i]
                    + (nums[i] == 0 ? 1 : 0);
        }

        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int low = i + 1;
            int high = n;
            int best = i;

            // Search for the farthest valid endpoint
            while (low <= high) {
                int mid = low + (high - low) / 2;
                int zeros = prefix[mid] - prefix[i];

                if (zeros <= k) {
                    best = mid;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            maxLen = Math.max(maxLen, best - i);
        }

        return maxLen;
    }
}
