class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        // Max consecutive digits is 3 (max value 999), so diff ranges from -999 to +999
        this.memo = new Boolean[n + 1][m + 1][2000];
        
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        // Base case: both strings reached the end
        if (i == n && j == m) {
            return diff == 0;
        }

        // Offset diff by 1000 to handle negative indices in the memo table
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // Case 1: s1[i] is a digit -> expand consecutive digits (up to 3) and add to diff
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < Math.min(i + 3, n) && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 2: s2[j] is a digit -> expand consecutive digits (up to 3) and subtract from diff
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < Math.min(j + 3, m) && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 3: Neither is a digit (both are letters or at string end)
        else {
            if (diff > 0) {
                // s1 has extra wildcard length; consume 1 letter from s2
                if (j < m && dfs(i, j + 1, diff - 1)) {
                    res = true;
                }
            } else if (diff < 0) {
                // s2 has extra wildcard length; consume 1 letter from s1
                if (i < n && dfs(i + 1, j, diff + 1)) {
                    res = true;
                }
            } else {
                // diff == 0: both pointers must point to matching letters
                if (i < n && j < m && s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0)) {
                    res = true;
                }
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}
