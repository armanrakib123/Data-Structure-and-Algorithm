import java.util.ArrayList;
import java.util.List;

public class NQueens {

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> allSolutions = new ArrayList<>();
        char[][] board = new char[n][n];

        // বোর্ডকে ফাঁকা করে ইনিশিয়ালাইজ করা
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        // কুইন বসানোর প্রক্রিয়া শুরু করা
        solve(board, 0, allSolutions);
        return allSolutions;
    }

    // মূল রিকার্সিভ ব্যাকট্র্যাকিং ফাংশন
    // 'row' বর্তমান সারিকে নির্দেশ করে যেখানে কুইন বসাতে হবে
    private void solve(char[][] board, int row, List<List<String>> allSolutions) {
        // বেস কেইস: যদি সব কুইন সফলভাবে বসানো হয়
        if (row == board.length) {
            allSolutions.add(constructSolution(board));
            return;
        }

        // বর্তমান সারির প্রতিটি কলামে কুইন বসানোর চেষ্টা করা
        for (int col = 0; col < board.length; col++) {
            // কুইন বসানো কি নিরাপদ?
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q'; // কুইন বসানো হলো

                solve(board, row + 1, allSolutions); // পরবর্তী সারির জন্য রিকার্সিভ কল

                board[row][col] = '.'; // ব্যাকট্র্যাক: কুইন সরিয়ে ফেলা হলো (অন্য পথ চেষ্টা করার জন্য)
            }
        }
    }

    // একটি নির্দিষ্ট (row, col) স্থানে কুইন বসানো নিরাপদ কিনা তা পরীক্ষা করা
    private boolean isSafe(char[][] board, int row, int col) {
        // 1. একই কলামে অন্য কুইন আছে কিনা?
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // 2. বাম উপরের তির্যক (Diagonal) বরাবর অন্য কুইন আছে কিনা?
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // 3. ডান উপরের তির্যক (Diagonal) বরাবর অন্য কুইন আছে কিনা?
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true; // সব পরীক্ষা পাস হলে নিরাপদ
    }

    // সমাধান বোর্ডকে List<String> ফরম্যাটে রূপান্তর করা
    private List<String> constructSolution(char[][] board) {
        List<String> solution = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            solution.add(new String(board[i]));
        }
        return solution;
    }

    public static void main(String[] args) {
        NQueens solver = new NQueens();
        int n = 4; // 4x4 বোর্ডের জন্য
        List<List<String>> solutions = solver.solveNQueens(n);

        System.out.println("Solutions for N = " + n + " Queens problem:");
        for (List<String> solution : solutions) {
            for (String row : solution) {
                System.out.println(row);
            }
            System.out.println();
        }
        /*
        Output for N=4:
        .Q..
        ...Q
        Q...
        ..Q.

        ..Q.
        Q...
        ...Q
        .Q..
        */
    }
}