class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }

        int count = 0;

        for(int i=0; i<26; i++){
            if(freq[i] > 0){
                count++;
            }
        }

        int ans = count - k;

        Arrays.sort(freq);

        int sum = 0;
        int idx = -1;

        for(int i=0; i<freq.length; i++){
            if(freq[i] != 0){
                idx = i;
                break;
            }
        }

        for(int i=idx; i<idx+ans; i++){
            sum+=freq[i];
        }

        return sum;
    }
}