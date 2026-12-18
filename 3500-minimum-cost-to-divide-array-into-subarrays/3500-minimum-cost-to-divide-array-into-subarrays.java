import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        
        // Build 1-indexed prefix sums for nums and cost to avoid overflow and query ranges in O(1)
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // dp[i] = minimum cost to divide suffix nums[i..n-1] into subarrays
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0;

        // Fill DP table backwards from the end of the array
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                // Cost of subarray nums[i..j] without the 'i' multiplier
                long currentSubarrayCost = prefixNums[j + 1] * (prefixCost[j + 1] - prefixCost[i]);
                
                // Add 'k' for every remaining element from i to n-1
                long kContribution = (long) k * (prefixCost[n] - prefixCost[i]);
                
                dp[i] = Math.min(dp[i], currentSubarrayCost + kContribution + dp[j + 1]);
            }
        }

        return dp[0];
    }
}
