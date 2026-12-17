class Solution {
    public int uniquePathsIII(int[][] grid) {
        return find(grid);
    }

    public int find(int[][] board) {
        boolean[][] dp = new boolean[board.length][board[0].length];
        int row = -1;
        int col = -1;
        int remaining = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 1) {
                    row = i;
                    col = j;
                }
                if (board[i][j] != -1)
                    remaining++;
            }
        }
        return uniquePath3(board, row, col, dp, remaining);
    }

    public int uniquePath3(int[][] board, int row, int col, boolean[][] dp, int remaining) {
        if (row < 0 || col < 0 || row >= board.length || col >= board[0].length)
            return 0;
        if (board[row][col] == -1 || dp[row][col])
            return 0;
        remaining--;
        if (board[row][col] == 2) {
            return remaining == 0 ? 1 : 0;
        }
        dp[row][col] = true;
        int up = uniquePath3(board, row - 1, col, dp, remaining);
        int down = uniquePath3(board, row + 1, col, dp, remaining);
        int left = uniquePath3(board, row, col - 1, dp, remaining);
        int right = uniquePath3(board, row, col + 1, dp, remaining);
        dp[row][col] = false;
        return up + down + left + right;
    }
}