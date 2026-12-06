import java.util.*;

class Solution {

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> res = new ArrayList<>();
        // res stores all the valid N-Queens board configurations

        char[][] board = new char[n][n];
        // Create an n x n chessboard
        // Each cell will contain either '.' or 'Q'

        for (int i = 0; i < n; i++) {
            // Go through every row of the board

            Arrays.fill(board[i], '.');
            // Fill every cell in this row with '.'
            // '.' means the cell is empty
        }

        solve(0, board, res);
        // Start placing queens from row 0

        return res;
        // Return all valid board configurations
    }

    void solve(int row, char[][] board, List<List<String>> res) {

        if (row == board.length) {
            // If row reaches n, it means we successfully placed
            // a queen in every row

            List<String> list = new ArrayList<>();
            // Create a list to store the current board as Strings

            for (char[] r : board) {
                // Go through every row of the board

                list.add(new String(r));
                // Convert the char[] row into a String
                // Example: ['.', 'Q', '.', '.'] becomes ".Q.."
            }

            res.add(list);
            // Add this complete valid board to the result

            return;
            // This solution is complete, so stop this recursive path
        }

        for (int col = 0; col < board.length; col++) {
            // Try placing the queen in every column of the current row

            if (isSafe(board, row, col)) {
                // Check whether placing a queen at this position is safe

                board[row][col] = 'Q';
                // PLACE the queen at the current row and column

                solve(row + 1, board, res);
                // EXPLORE the next row
                // We move to row + 1 because we place one queen per row

                board[row][col] = '.';
                // UNDO the choice
                // Remove the queen so we can try another column
            }
        }
    }

    boolean isSafe(char[][] board, int row, int col) {

        for (int i = 0; i < row; i++) {
            // Check all rows above the current row
            // We only need to check above because lower rows
            // have not been filled yet

            if (board[i][col] == 'Q')
                return false;
            // If another queen exists in the same column,
            // the current position is not safe
        }

        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0;
             i--, j--) {

            // Move diagonally up-left
            // i decreases row by row
            // j decreases column by column

            if (board[i][j] == 'Q')
                return false;
            // If a queen is found on the upper-left diagonal,
            // the current position is not safe
        }

        for (int i = row - 1, j = col + 1;
             i >= 0 && j < board.length;
             i--, j++) {

            // Move diagonally up-right
            // i decreases the row
            // j increases the column

            if (board[i][j] == 'Q')
                return false;
            // If a queen is found on the upper-right diagonal,
            // the current position is not safe
        }

        return true;
        // No queen was found in the same column
        // or either diagonal
        // Therefore, this position is safe
    }
}