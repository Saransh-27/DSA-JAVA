class Solution {
    public int numSquares(int n) {
        int sqrt = (int)Math.sqrt(n);
        int[][] dp = new int[n + 1][sqrt + 1];
        for(int[] row: dp) Arrays.fill(row, -1);
        return numSqr(n, sqrt, dp);
    }

    public int numSqr(int target, int n, int[][] dp) {
        if(target == 0) {
            return 0;
        }
        if(n < 1 || target < 0) return Integer.MAX_VALUE/2;
         if (dp[target][n] != -1) return dp[target][n];
        int sameElm = 1+numSqr(target - n*n, n, dp);
        int nextElm = numSqr(target, n-1, dp);
        return dp[target][n] = Math.min(sameElm, nextElm);
    }
}