public class NQueens {
    private static void printSolution(int[][] board, int N) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private static boolean isSafe(int[][] board, int row, int col, int N) {
        // Check this row on the left
        for (int i = 0; i < col; i++) {
            if (board[row][i] == 1) {
                return false;
            }
        }

        // Check upper diagonal on the left
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        // Check lower diagonal on the left
        for (int i = row, j = col; j >= 0 && i < N; i++, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    private static boolean solveNQueensUtil(int[][] board, int col, int N) {
        if (col >= N) {
            printSolution(board, N);
            return true; // Return true to find all solutions
        }

        boolean res = false;
        for (int i = 0; i < N; i++) {
            if (isSafe(board, i, col, N)) {
                board[i][col] = 1; // Place the queen

                // Recur to place the rest of the queens
                res = solveNQueensUtil(board, col + 1, N) || res;

                board[i][col] = 0; // Backtrack
            }
        }

        return res;
    }

    public static void solveNQueens(int N) {
        int[][] board = new int[N][N];

        if (!solveNQueensUtil(board, 0, N)) {
            System.out.println("No solution exists");
        }
    }

    public static void main(String[] args) {
        int N = 4; // Change this value for different board sizes
        solveNQueens(N);
    }
}
