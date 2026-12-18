
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        java.util.Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {

                long subarrayCost = prefixCost[i] - prefixCost[j];

                long current = (prefixNums[i] + k) * subarrayCost;

                // Extra contribution from previous partitions
                if (j > 0) {
                    current += (long) k * (prefixCost[n] - prefixCost[j]);
                }

                dp[i] = Math.min(dp[i], dp[j] + current);
            }
        }

        return dp[n];
    }
}
