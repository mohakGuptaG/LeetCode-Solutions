class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        
        int n = s.length();
        long totalAppeal = 0;
        
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            // Cast to long to prevent integer overflow for n up to 10^5
            totalAppeal += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        
        return totalAppeal;
    }
}
