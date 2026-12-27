class Solution {
    public int uniquePathsWithObstacles(int[][] ob) {
        
        int m = ob.length;
        int n = ob[0].length;

        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (ob[i][j] == 1) {
                    dp[i][j] = 0;
                    continue;
                }  

                if (i == 0 && j == 0) {
                    dp[i][j] = 1;
                    continue; 
                }

                int left = 0;
                int up = 0;

                if (i - 1 >= 0) 
                    left = dp[i - 1][j];

                if (j - 1 >= 0) 
                    up = dp[i][j - 1];

                dp[i][j] = left + up;
            }
        }

        return dp[m - 1][n - 1];
    }
}