

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Map each value to its index in nums
        Map<Integer, Integer> valToIdx = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            valToIdx.put(nums[i], i);
        }

        // Apply each replacement in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = valToIdx.get(oldVal);
            nums[idx] = newVal;

            // Update the map for subsequent operations
            valToIdx.remove(oldVal);
            valToIdx.put(newVal, idx);
        }

        return nums;
    }
}
