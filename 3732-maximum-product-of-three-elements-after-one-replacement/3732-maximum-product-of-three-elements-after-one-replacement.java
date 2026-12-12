class Solution {
    public long maxProduct(int[] nums) {
        long a1 = 0, a2 = 0;
        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v > a1) {
                a2 = a1;
                a1 = v;
            } else if (v > a2) {
                a2 = v;
            }
        }
        return 100000L * a1 * a2;
    }
}