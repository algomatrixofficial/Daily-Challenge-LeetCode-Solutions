class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        int n = costs.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
        int l = 0, r = n - 1;
        for (int i = 0; i < candidates && l <= r; i++) {
            pq.offer(new int[]{costs[l], l});
            l++;
        }
        for (int i = 0; i < candidates && l <= r; i++) {
            pq.offer(new int[]{costs[r], r});
            r--;
        }

        long total = 0;
        for (int i = 0; i < k; i++) {
            int[] w = pq.poll();
            total += w[0];
            if (l <= r) {
                if (w[1] < l) {
                    pq.offer(new int[]{costs[l], l});
                    l++;
                } else {
                    pq.offer(new int[]{costs[r], r});
                    r--;
                }
            }
        }
        return total;
    }
}