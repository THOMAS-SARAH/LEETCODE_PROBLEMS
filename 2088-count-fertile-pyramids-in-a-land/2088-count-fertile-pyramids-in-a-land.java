class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Reverse the grid vertically to reuse the same helper for inverse pyramids
        int[][] reversedGrid = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversedGrid[i] = grid[m - 1 - i].clone();
        }
        
        return count(grid, m, n) + count(reversedGrid, m, n);
    }
    
    private int count(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int total = 0;
        
        // Initialize the bottom row
        for (int c = 0; c < n; c++) {
            dp[m - 1][c] = grid[m - 1][c];
        }
        
        // Build DP table from bottom to top
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (c > 0 && c < n - 1 && grid[r + 1][c] == 1) {
                        dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]);
                    } else {
                        dp[r][c] = 1;
                    }
                    // A max height of h yields (h - 1) valid pyramids
                    total += dp[r][c] - 1;
                }
            }
        }
        
        return total;
    }
}