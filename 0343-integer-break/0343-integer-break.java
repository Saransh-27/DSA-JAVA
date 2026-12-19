class Solution {
    public int integerBreak(int n){
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return integerBreakV2(n, dp);
    }
    public int integerBreakV2(int n, int[] dp) {
        int max = 0;
        if(n == 2) return 1;
        if(dp[n-1] != -1) return dp[n-1];
        for(int i =1; i<= n / 2; i++){
            int split = i * integerBreakV2(n - i, dp);
            int skip = i * (n-i);
            max = Math.max(max, Math.max(skip, split));
        }
        return dp[n-1] = max;
    }
}