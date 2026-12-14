class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[][] dp = new int[obstacleGrid.length][obstacleGrid[0].length];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return uniquePath2(obstacleGrid, 0, 0, dp);
    }

    public int uniquePath2(int[][] board, int row, int col, int[][] dp) {
        if (row == board.length || col == board[0].length || board[row][col] == 1)
            return 0;
        if (row == board.length - 1 && col == board[0].length - 1)
            return 1;
        if (dp[row][col] != -1)
            return dp[row][col];
        int right = uniquePath2(board, row, col + 1, dp);
        int down = uniquePath2(board, row + 1, col, dp);
        return dp[row][col] = right + down;
    }
}