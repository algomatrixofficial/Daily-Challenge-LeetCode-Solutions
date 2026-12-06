class Solution {
    public int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        int ops = 0;
        for (int x : nums) {
            int need = k - x;
            int c = count.getOrDefault(need, 0);
            if (c > 0) {
                ops++;
                count.put(need, c - 1);
            } else {
                count.put(x, count.getOrDefault(x, 0) + 1);
            }
        }
        return ops;
    }
}