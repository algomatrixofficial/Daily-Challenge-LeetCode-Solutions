import java.util.*;

class Solution {
    long INF = Long.MAX_VALUE / 4;
    int[] V;
    int m;

    public int minOperations(int[] nums, int k) {
        int n = nums.length;
        if (k == 0) return 0;
        if (k > n / 2) return -1;
        TreeSet<Integer> set = new TreeSet<>();
        for (int x : nums) { set.add(x - 1); set.add(x); set.add(x + 1); }
        m = set.size();
        V = new int[m];
        int t = 0;
        for (int x : set) V[t++] = x;
        long best = INF;
        long[] d0 = new long[(k + 1) * m], d1 = new long[(k + 1) * m];
        long[] e0 = new long[(k + 1) * m], e1 = new long[(k + 1) * m];
        long[] pre = new long[m + 1], suf = new long[m + 1];
        int[] a = new int[n];
        for (int c = 0; c < n; c++) {
            for (int i = 0; i < n; i++) a[i] = nums[(c + 1 + i) % n];
            Arrays.fill(d0, INF);
            Arrays.fill(d1, INF);
            for (int v = 0; v < m; v++) d0[v] = Math.abs((long) V[v] - a[0]);
            for (int i = 1; i < n; i++) {
                Arrays.fill(e0, INF);
                Arrays.fill(e1, INF);
                boolean last = i == n - 1;
                int lim = Math.min(k, (i + 1) / 2);
                for (int cnt = 0; cnt <= lim; cnt++) {
                    int base = cnt * m;
                    long all0 = INF;
                    pre[0] = INF;
                    for (int v = 0; v < m; v++) {
                        long x = d0[base + v];
                        if (x < all0) all0 = x;
                        pre[v + 1] = all0;
                    }
                    suf[m] = INF;
                    for (int v = m - 1; v >= 0; v--) suf[v] = Math.min(suf[v + 1], d1[base + v]);
                    if (all0 >= INF && suf[0] >= INF) continue;
                    int nb = Math.min(k, cnt + 1) * m;
                    int ai = a[i];
                    for (int w = 0; w < m; w++) {
                        long cost = Math.abs((long) V[w] - ai);
                        long b0 = Math.min(all0, suf[w + 1]);
                        if (b0 < INF) {
                            long val = b0 + cost;
                            if (val < e0[base + w]) e0[base + w] = val;
                        }
                        if (!last && pre[w] < INF) {
                            long val = pre[w] + cost;
                            if (val < e1[nb + w]) e1[nb + w] = val;
                        }
                    }
                }
                long[] tmp = d0; d0 = e0; e0 = tmp;
                tmp = d1; d1 = e1; e1 = tmp;
            }
            for (int v = 0; v < m; v++) best = Math.min(best, d0[k * m + v]);
        }
        if (n % 2 == 0) {
            long[] dp = new long[m], nd = new long[m];
            for (int o = 0; o < 2; o++) {
                for (int i = 0; i < n; i++) a[i] = nums[(o + i) % n];
                for (int v0 = 0; v0 < m; v0++) {
                    Arrays.fill(dp, INF);
                    dp[v0] = Math.abs((long) V[v0] - a[0]);
                    for (int i = 1; i < n; i++) {
                        Arrays.fill(nd, INF);
                        if (i % 2 == 1) {
                            suf[m] = INF;
                            for (int v = m - 1; v >= 0; v--) suf[v] = Math.min(suf[v + 1], dp[v]);
                            for (int w = 0; w < m; w++) if (suf[w + 1] < INF) nd[w] = suf[w + 1] + Math.abs((long) V[w] - a[i]);
                        } else {
                            pre[0] = INF;
                            for (int v = 0; v < m; v++) pre[v + 1] = Math.min(pre[v], dp[v]);
                            for (int w = 0; w < m; w++) if (pre[w] < INF) nd[w] = pre[w] + Math.abs((long) V[w] - a[i]);
                        }
                        long[] tmp = dp; dp = nd; nd = tmp;
                    }
                    for (int w = 0; w < v0; w++) best = Math.min(best, dp[w]);
                }
            }
        }
        return best >= INF ? -1 : (int) best;
    }
}