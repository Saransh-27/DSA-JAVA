class Solution {
    public List<List<String>> solveNQueens(int n) {
        boolean[][] Board = new boolean[n][n];
        List<List<String>> ans = new ArrayList<>();
        queens(Board, 0, ans);
        return ans;
    }

    public void queens(boolean[][] Board, int row, List<List<String>> ans) {
        if (row == Board.length) {
            ans.add(display1(Board));
            return;
        }
        for (int col = 0; col < Board.length; col++) {
            if (isSafe(Board, row, col)) {
                Board[row][col] = true;
                queens(Board, row + 1, ans);
                Board[row][col] = false;
            }
        }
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

    public List<String> display1(boolean[][] Board) {
        List<String> ans = new ArrayList<>();
        for (boolean[] row : Board) {
            StringBuilder str = new StringBuilder();
            for (boolean elm : row) {
                if (elm) {
                    str.append("Q");
                } else {
                    str.append(".");
                }
            }
            ans.add(str.toString());
        }
        return ans;
    }
}