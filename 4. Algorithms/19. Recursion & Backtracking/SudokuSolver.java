public class SudokuSolver {

    public boolean solveSudoku(char[][] board) {
        // This method should return the result of the recursive solve function.
        return solve(board);
    }

    private boolean solve(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') { // যদি খালি ঘর পাওয়া যায়
                    for (char num = '1'; num <= '9'; num++) { // 1 থেকে 9 পর্যন্ত প্রতিটি সংখ্যা চেষ্টা করুন
                        if (isValid(board, i, j, num)) {
                            board[i][j] = num; // সংখ্যা বসানো হলো

                            if (solve(board)) { // পরবর্তী খালি ঘরের জন্য রিকার্সিভ কল
                                return true; // যদি সমাধান পাওয়া যায়, true ফেরত দিন
                            } else {
                                board[i][j] = '.'; // ব্যাকট্র্যাক: সংখ্যা সরিয়ে ফেলুন
                            }
                        }
                    }
                    return false; // কোনো সংখ্যাই কাজ করেনি, ব্যাকট্র্যাক
                }
            }
        }
        return true; // কোনো খালি ঘর নেই, সমাধান পাওয়া গেছে
    }

    private boolean isValid(char[][] board, int row, int col, char num) {
        // সারি চেক (Check row)
        for (int j = 0; j < 9; j++) {
            if (board[row][j] == num) {
                return false;
            }
        }

        // কলাম চেক (Check column)
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == num) {
                return false;
            }
        }

        // 3x3 সাব-গ্রিড চেক (Check 3x3 sub-grid)
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * A utility function to print the Sudoku board in a readable format.
     * @param board The 9x9 Sudoku board to print.
     */
    public void printBoard(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
                if ((j + 1) % 3 == 0 && j != 8) {
                    System.out.print("| ");
                }
            }
            System.out.println();
            if ((i + 1) % 3 == 0 && i != 8) {
                System.out.println("---------------------");
            }
        }
    }

    public static void main(String[] args) {
        char[][] board = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        SudokuSolver solver = new SudokuSolver();
        System.out.println("Original Sudoku Board:");
        solver.printBoard(board);
        System.out.println("\nSolving...\n");

        if (solver.solveSudoku(board)) {
            System.out.println("Solved Sudoku Board:");
            solver.printBoard(board);
        } else {
            System.out.println("No solution exists.");
        }
    }
}