class Solution {
    public int countPyramids(int[][] grid) {
        return countUpright(copyGrid(grid)) + countUpright(reverseRows(grid));
    }

    private int countUpright(int[][] dp) {
        int m = dp.length;
        int n = dp[0].length;
        int count = 0;

        // Start from second-to-last row and move up
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1) {
                    int minBelow = Math.min(
                        dp[i + 1][j],
                        Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1])
                    );
                    dp[i][j] = minBelow + 1;
                    // Subtract 1 because a single cell (height 1) isn't a valid pyramid
                    count += dp[i][j] - 1;
                }
            }
        }
        return count;
    }

    private int[][] copyGrid(int[][] grid) {
        int[][] copy = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }
        return copy;
    }

    private int[][] reverseRows(int[][] grid) {
        int m = grid.length;
        int[][] reversed = new int[m][];
        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i].clone();
        }
        return reversed;
    }
}
