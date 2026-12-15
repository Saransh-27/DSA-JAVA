class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        int[] dp1 = new int[nums.length];
        Arrays.fill(dp1, -1);
        int[] dp2 = new int[nums.length];
        Arrays.fill(dp2, -1);
        // We use separate DP arrays because the answer depends on both idx and end.
        // The same idx can have different answers in the two ranges, so memoization must be reset.
        int case1 = robb(nums, 0, nums.length-1, dp1); //we take 1st elem and ignore the last bcz they are adjcent.
        int case2 = robb(nums, 1, nums.length, dp2); //we skip 1st elem and take the last.
        return Math.max(case1, case2); //Here we return the max of both cases.
    }

    public int robb(int[] nums, int idx, int end, int[] dp){
        if(idx >= end){
            return 0;
        }
        if(dp[idx] != -1) return dp[idx];
        int rob = nums[idx] + robb(nums, idx+2, end, dp);
        int skip = robb(nums, idx+1, end, dp);
        dp[idx] = Math.max(rob, skip);
        return dp[idx];
    }
}