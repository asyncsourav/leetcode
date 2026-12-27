class Solution {
    public int rob(int[] nums) {
        
        int n = nums.length;
        if (n == 1) return nums[0];

        int case1 = robLinear(nums, 0, n - 2);
        int case2 = robLinear(nums, 1, n - 1);

        return Math.max(case1, case2);
    }

    private int robLinear(int[] nums, int start, int end) {

        int n = nums.length;
        int[] dp = new int[n];

        dp[start] = nums[start];
        if (start < end) 
            dp[start + 1] = Math.max(nums[start], nums[start + 1]);

        for (int i = start + 2; i <= end; i++) {
            int pick = nums[i] + dp[i - 2];
            int notpick = dp[i - 1];

            dp[i] = Math.max(pick, notpick);
        }

        return dp[end];
    }
}