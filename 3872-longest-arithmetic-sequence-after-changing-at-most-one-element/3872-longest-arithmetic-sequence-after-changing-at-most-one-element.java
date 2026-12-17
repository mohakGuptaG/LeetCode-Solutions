class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        // left[i]: length of longest arithmetic subarray ending at i
        int[] left = new int[n];
        // right[i]: length of longest arithmetic subarray starting at i
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Try modifying element at index i
        for (int i = 0; i < n; i++) {
            // 1. Extend the arithmetic subarray ending at i - 1 by 1
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // 2. Extend the arithmetic subarray starting at i + 1 by 1
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // 3. Bridge left[i - 1] and right[i + 1] by replacing nums[i]
            if (i > 0 && i + 1 < n) {
                int totalDiff = nums[i + 1] - nums[i - 1];
                if (totalDiff % 2 == 0) {
                    int d = totalDiff / 2;
                    int len = 3; // nums[i - 1], new nums[i], nums[i + 1]

                    if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) {
                        len += left[i - 1] - 1;
                    }
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                        len += right[i + 1] - 1;
                    }
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}
