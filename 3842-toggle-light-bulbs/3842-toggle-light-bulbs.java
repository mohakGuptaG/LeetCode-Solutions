class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[100];

        for(int i=0; i<bulbs.size(); i++){
            arr[bulbs.get(i) - 1] = !arr[bulbs.get(i) - 1];
        }

        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<arr.length; i++){
            if(arr[i]){
                ans.add(i+1);
            }
        }

        return ans;
    }
}