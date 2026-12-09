class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int left = 0;
        int right = sub.length() - 1;

        boolean[][] mykey = new boolean[256][256];

        for(int i=0; i<mappings.length; i++){
            mykey[mappings[i][0]][mappings[i][1]] = true;
        }

        for(int i=right; i<s.length(); i++){
            if(check(s, sub, left, i, mappings, mykey)){
                return true;
            }
            left++;
        }

        return false;
    }

    public static boolean check(String s, String sub, int left, int right, char[][] mappy, boolean[][] mykeys){
        
        for(int k=left; k<=right; k++){
            if(s.charAt(k)!=sub.charAt(k - left)){
                if(!mykeys[sub.charAt(k - left)][s.charAt(k)]){
                    return false;
                }
            }
        }

        return true;
    }
}