class Solution {
    public int minimumAverageDifference(int[] nums) {
        long [] pre = new long[nums.length];
        long mindiff = Integer.MAX_VALUE;

        long sum1 = 0;
        int ans = nums.length;

        for(int i=0; i<nums.length; i++){
            sum1 += nums[i];
            pre[i] = sum1;
        }

        long preavg = 0, postavg = 0;

        for(int i=0; i<nums.length; i++){
            preavg = pre[i] / (i + 1);

            if(i==nums.length - 1) postavg = 0;
            else postavg = (pre[nums.length - 1] - pre[i]) / (nums.length - i - 1);

           if(mindiff == Math.abs(postavg - preavg)){
                ans = Math.min(ans, i);
           }
            else if(mindiff > Math.abs(postavg - preavg)){
                mindiff = Math.abs(postavg - preavg);
                ans = i;
           }
        }

        return ans;
    }
}