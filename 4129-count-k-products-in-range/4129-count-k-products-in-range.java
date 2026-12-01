class Solution {
    boolean[] mark;
    long R;

    void dfs(long P, long m, int t) {
        if (t == 1) {
            for (long b = m; P * b <= R; b++) mark[(int) (P * b)] = true;
            return;
        }
        for (long a = m; ; a++) {
            long prod = P;
            for (int i = 0; i < t && prod <= R; i++) prod *= (a + i);
            if (prod > R) return;
            dfs(P * a, a + 1, t - 1);
        }
    }

    public int countKProducts(int k, int l, int r) {
        if (k >= 10) return 0;
        R = r;
        mark = new boolean[r + 1];
        dfs(1, 2, k - 1);
        int cnt = 0;
        for (int n = l; n <= r; n++) if (mark[n]) cnt++;
        return cnt;
    }
}