class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0L;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long cur = dp[j]
                        + prefNum[i] * (prefCost[i] - prefCost[j])
                        + (long) k * (totalCost - prefCost[j]);
                if (cur < dp[i]) {
                    dp[i] = cur;
                }
            }
        }

        return dp[n];
    }
}