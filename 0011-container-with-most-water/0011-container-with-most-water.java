class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int max = 0;

        while(left < right){
            if(height[left] <= height[right]){
                int curr = height[left] * (right - left);
                max = Math.max(max, curr);
                left++;
            }
            else{
                int curr = height[right] * (right - left);
                max = Math.max(max, curr);
                right--;
            }
        }

        return max;
    }
}