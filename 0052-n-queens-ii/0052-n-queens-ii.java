class Solution {
    public int totalNQueens(int n) {
        boolean[][] Board = new boolean[n][n];        
        return queens(Board, 0);
    }

    public int queens(boolean[][] Board, int row) {
        if (row == Board.length) {
            return 1;
        }
        int count = 0;
        for (int col = 0; col < Board.length; col++) {
            if (isSafe(Board, row, col)) {
                Board[row][col] = true;
                count += queens(Board, row + 1);
                Board[row][col] = false;
            }
        }
        return count;
    }

    public Boolean isSafe(boolean[][] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i][col]) {
                return false;
            }
        }

        int maxLeft = Math.min(row, col);
        for (int i = 1; i <= maxLeft; i++) {
            if (board[row - i][col - i]) {
                return false;
            }
        }

        int maxRight = Math.min(row, board.length - col - 1);
        for (int i = 1; i <= maxRight; i++) {
            if (board[row - i][col + i]) {
                return false;
            }
        }
        return true;
    }

}