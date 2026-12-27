class Solution {
    public int maximumPoints(int mat[][]) {
        
        int m = mat.length;
        int n = mat[0].length;
        
        int[][] dp = new int[m][n + 1];
        
        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }
        
        return cal(dp, mat, m - 1, n); 
    }
    
    private int cal(int[][] dp, int[][] mat, int day, int last) {
        
        if (day == 0) {
            int maxi = 0;
            
            for (int i = 0; i < 3; i++) {
                if (i != last) {
                    maxi = Math.max(maxi, mat[day][i]);
                }
            }
            
            return maxi;
        }
        
        if (dp[day][last] != -1) 
            return dp[day][last];
            
        int maxi = 0;
            
        for (int i = 0; i < 3; i++) {
            if (i != last) {
                maxi = Math.max(maxi, mat[day][i] + cal(dp, mat, day - 1, i));
            }
        }
        
        dp[day][last] = maxi;
        
        return dp[day][last];
    }
}