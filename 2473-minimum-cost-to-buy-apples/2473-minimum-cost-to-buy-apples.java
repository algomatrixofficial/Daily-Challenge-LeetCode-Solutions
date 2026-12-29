class Solution {
    public long[] minCost(int n, int[][] roads, int[] appleCost, int k) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] r : roads) {
            g.get(r[0] - 1).add(new int[]{r[1] - 1, r[2]});
            g.get(r[1] - 1).add(new int[]{r[0] - 1, r[2]});
        }
        long[] dist = new long[n];
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        for (int i = 0; i < n; i++) {
            dist[i] = appleCost[i];
            pq.add(new long[]{dist[i], i});
        }
        while (!pq.isEmpty()) {
            long[] c = pq.poll();
            int u = (int) c[1];
            if (c[0] > dist[u]) continue;
            for (int[] e : g.get(u)) {
                long nd = c[0] + (long) e[1] * (k + 1);
                if (nd < dist[e[0]]) {
                    dist[e[0]] = nd;
                    pq.add(new long[]{nd, e[0]});
                }
            }
        }
        return dist;
    }
}