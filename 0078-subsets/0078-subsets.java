class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> res = new ArrayList<>();

        int i = 0;

        solved(nums, i, res, ans);

        return ans;
    }

    public static void solved (int[] nums, int idx, List<Integer> res, List<List<Integer>> ans){

        if(idx > nums.length - 1){
            ans.add(new ArrayList<>(res));
            return;
        }

        res.add(nums[idx]);

        solved(nums, idx + 1, res, ans);

        res.remove(res.size()-1);

        solved(nums, idx + 1, res, ans);
    }
}