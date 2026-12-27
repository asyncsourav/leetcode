class Solution {
    public int findMaxSum(int arr[]) {
        
        int n = arr.length;
        int[] dp = new int[n + 1];
        
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0], arr[1]);
    
        for (int i = 2; i < n; i++) {
            
            int notpick = dp[i - 1];
            int pick = Integer.MAX_VALUE;
            
            if (i > 1) {
                pick = arr[i] + dp[i - 2];
            }
            
            dp[i] = Math.max(pick, notpick);
        }
        
        return dp[n - 1];
    }
}