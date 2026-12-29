import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prereq = new int[n];

        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        int limit = 1 << n;
        long[] dp = new long[limit];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < limit; mask++) {

            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) continue;

                if ((mask & prereq[i]) != prereq[i]) continue;

                int next = mask | (1 << i);

                dp[next] = Math.max(
                        dp[next],
                        dp[mask] + (long) score[i] * pos
                );
            }
        }

        return (int) dp[limit - 1];
    }
}