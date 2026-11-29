class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int a = find(parent, requests[i][0]);
            int b = find(parent, requests[i][1]);
            boolean ok = true;
            for (int[] r : restrictions) {
                int x = find(parent, r[0]);
                int y = find(parent, r[1]);
                if ((a == x && b == y) || (a == y && b == x)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                parent[a] = b;
                res[i] = true;
            }
        }
        return res;
    }
    int find(int[] p, int x) {
        if (p[x] != x) p[x] = find(p, p[x]);
        return p[x];
    }
}