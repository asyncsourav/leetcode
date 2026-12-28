class Solution {
    public int cherryPickup(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][][] dp = new int[m][n][n];

        for (int[][] row : dp) {
            for (int[] arr : row) {
                Arrays.fill(arr, -1);
            }
        }

        return solve(0, 0, n - 1, grid, dp);
    }

    private int solve(int i, int j1, int j2, int[][] grid, int[][][] dp) {
        int m = grid.length;
        int n = grid[0].length;

        if (j1 < 0 || j1 >= n || j2 < 0 || j2 >= n) {
            return Integer.MIN_VALUE;
        }

        if (i == m - 1) {
            if (j1 == j2) 
                return grid[i][j1];

            return grid[i][j1] + grid[i][j2];
        }

        if (dp[i][j1][j2] != -1)
            return dp[i][j1][j2];

        int cherries = grid[i][j1];

        if (j1 != j2)
            cherries += grid[i][j2];

        int maxi = Integer.MIN_VALUE;

        for (int dj1 = -1; dj1 <= 1; dj1++) {
            for (int dj2 = -1; dj2 <= 1; dj2++) {

                int next = solve(i + 1, j1 + dj1, j2 + dj2, grid, dp);
                maxi = Math.max(maxi, next);
            }
        }

        return dp[i][j1][j2] = cherries + maxi;
    }
}
