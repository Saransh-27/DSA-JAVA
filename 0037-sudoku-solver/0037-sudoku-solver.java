class Solution {
    public void solveSudoku(char[][] board) {
        sudokuSolver(board);
    }

    public boolean sudokuSolver(char[][] board){
        int row = -1;
        int col = -1;
        boolean emptyLeft = true;
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == '.'){
                    row  = i;
                    col = j;
                    emptyLeft = false;
                    break;
                }
            }
            if(!emptyLeft) break;
        }

        if(emptyLeft) return true;

        for(char k = '1'; k<= '9'; k++){
            if(isSafeSudoku(board, row, col, k)){
                board[row][col] = k;
                if(sudokuSolver(board)) return true;
                else board[row][col] = '.';
            }
        }
        return false;
    }

    public boolean isSafeSudoku(char[][] board, int i, int j, int k) {
        for (char[] ints : board) {
            if (ints[j] == k) {
                return false;
            }
        }

        for(int col = 0; col < board[0].length; col++){
            if(board[i][col] == k){
                return false;
            }
        }

        int sqrt = (int)(Math.sqrt(board.length));
        int rowStart = i - i % sqrt;
        int colStart = j - j % sqrt;
        for(int row = rowStart; row < rowStart + sqrt; row++){
            for(int col = colStart; col < colStart + sqrt; col++){
                if(board[row][col] == k){
                    return false;
                }
            }
        }

        return true;
    }
}