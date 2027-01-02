class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int ans = -1;


        for(int i=0; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                int digit = Integer.valueOf(s.charAt(i) - '0');

                if(digit > max){
                    ans = max;
                    max = digit;
                }

                if(digit < max && digit > ans){
                    ans = digit;
                }
            }
        }

        return ans;
    }
}