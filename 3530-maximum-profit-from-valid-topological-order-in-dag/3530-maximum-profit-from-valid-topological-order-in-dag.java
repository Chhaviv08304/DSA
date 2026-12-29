
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        long[] dp = new long[total];
        java.util.Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE)
                continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0)
                    continue;

                if ((pre[i] & mask) == pre[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] + (long) score[i] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}
