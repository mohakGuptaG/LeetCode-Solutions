class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        // Quick edge cases
        if (n > m) return false;
        if (n == 1) return true; // Any 1-char string can match any char in non-empty t
        
        // left[i] = earliest index in t where s[0..i] completes matching
        int[] left = new int[n];
        Arrays.fill(left, m);
        
        int j = 0; // pointer for t
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                left[i] = j;
                j++;
            } else {
                break; // No further prefix can match
            }
        }
        
        // If s is already a valid subsequence without any replacement
        if (left[n - 1] < m) return true;
        
        // right[i] = latest index in t where s[i..n-1] starts matching
        int[] right = new int[n];
        Arrays.fill(right, -1);
        
        j = m - 1; // pointer for t from the end
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                right[i] = j;
                j--;
            } else {
                break; // No further suffix can match
            }
        }
        
        // Check if replacing s[i] makes it a valid subsequence
        for (int i = 0; i < n; i++) {
            int prevEnd = (i == 0) ? -1 : left[i - 1];
            int nextStart = (i == n - 1) ? m : right[i + 1];
            
            // We need at least 1 character in t strictly between prevEnd and nextStart
            if (prevEnd != m && nextStart != -1 && prevEnd + 1 < nextStart) {
                return true;
            }
        }
        
        return false;
    }
}
