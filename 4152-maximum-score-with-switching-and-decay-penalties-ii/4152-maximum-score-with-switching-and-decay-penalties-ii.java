class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;
        int[][] q = new int[3][n];
        long[][] b = new long[3][n];
        int[] head = new int[3];
        int[] tail = new int[3];
        long[] prefix = new long[3];
        long[] end = new long[3];

        for (int i = 0; i < n; i++) {
            long[] next = new long[3];
            for (int s = 0; s < 3; s++) {
                long best = 0;
                if (i > 0) {
                    best = Long.MIN_VALUE;
                    for (int p = 0; p < 3; p++) {
                        if (p != s) {
                            best = Math.max(best, end[p] - transitionCost[p][s]);
                        }
                    }
                }
                long d = decay[s];
                long x = i;
                b[s][i] = best - prefix[s] - d * (x * (x - 1) / 2);
                prefix[s] += events[i][s];

                if (d == 0) {
                    if (tail[s] == 0) {
                        q[s][tail[s]++] = i;
                    } else if (b[s][i] > b[s][q[s][0]]) {
                        q[s][0] = i;
                    }
                } else {
                    while (tail[s] - head[s] >= 2
                            && cross(b[s], q[s][tail[s] - 2], q[s][tail[s] - 1], d)
                            >= cross(b[s], q[s][tail[s] - 1], i, d)) {
                        tail[s]--;
                    }
                    q[s][tail[s]++] = i;
                    while (tail[s] - head[s] >= 2
                            && value(b[s], q[s][head[s] + 1], x, d)
                            >= value(b[s], q[s][head[s]], x, d)) {
                        head[s]++;
                    }
                }
                next[s] = prefix[s] - d * (x * (x + 1) / 2)
                        + value(b[s], q[s][head[s]], x, d);
            }
            end = next;
        }
        return Math.max(end[0], Math.max(end[1], end[2]));
    }

    long value(long[] b, int l, long x, long d) {
        return b[l] + d * l * x;
    }

    long cross(long[] b, int j, int k, long d) {
        return -Math.floorDiv(b[k] - b[j], d * (k - j));
    }
}