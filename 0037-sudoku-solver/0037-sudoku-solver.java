class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }

    private boolean solve(char[][] board) {
        int n = board.length;
        int row = -1;
        int col = -1;
        boolean solved = true;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == '.') {
                    row = i;
                    col = j;
                    solved = false;
                    break;
                }
            }
            if (!solved) {
                break;
            }
        }

        if (solved) {
            return true;
        }

        for (int number = 1; number <= 9; number++) {
            char ch = (char) ('0' + number);
            if (isSafe(board, row, col, ch)) {
                board[row][col] = ch;
                if (solve(board)) {
                    return true;
                }
                board[row][col] = '.'; // backtrack
            }
        }

        return false;
    }

    private boolean isSafe(char[][] board, int row, int col, char ch) {
        int n = board.length;

        // check row and column
        for (int i = 0; i < n; i++) {
            if (board[row][i] == ch || board[i][col] == ch) {
                return false;
            }
        }

        // check 3x3 sub-box
        int sqrt = (int) Math.sqrt(n);
        int rowStart = row - (row % sqrt);
        int colStart = col - (col % sqrt);

        for (int r = rowStart; r < rowStart + sqrt; r++) {
            for (int c = colStart; c < colStart + sqrt; c++) {
                if (board[r][c] == ch) {
                    return false;
                }
            }
        }

        return true;
    }
}