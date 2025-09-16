public class RatInAMaze {

    // প্রিন্ট করার জন্য একটি ইউটিলিটি ফাংশন
    public void printSolution(int[][] sol) {
        for (int i = 0; i < sol.length; i++) {
            for (int j = 0; j < sol.length; j++) {
                System.out.print(" " + sol[i][j] + " ");
            }
            System.out.println();
        }
    }

    // একটি নির্দিষ্ট (row, col) স্থানে যাওয়া নিরাপদ কিনা তা পরীক্ষা করা
    private boolean isSafe(int[][] maze, int row, int col) {
        // যদি (row, col) ম্যাট্রিক্সের সীমার মধ্যে থাকে এবং পথ খোলা থাকে (value 1)
        return (row >= 0 && row < maze.length &&
                col >= 0 && col < maze.length &&
                maze[row][col] == 1);
    }

    // প্রধান সলভার ফাংশন
    public boolean solveMaze(int[][] maze) {
        int N = maze.length;
        int[][] solution = new int[N][N]; // সমাধান ম্যাট্রিক্স 0 দিয়ে ইনিশিয়ালাইজ করা হবে

        if (!findPath(maze, 0, 0, solution)) {
            System.out.println("Solution does not exist");
            return false;
        }

        System.out.println("Solution found (Path marked with 1s):");
        printSolution(solution);
        return true;
    }

    // রিকার্সিভ ব্যাকট্র্যাকিং ফাংশন
    // row এবং col হলো বর্তমান স্থানাঙ্ক
    private boolean findPath(int[][] maze, int row, int col, int[][] solution) {
        int N = maze.length;

        // বেস কেইস: যদি গন্তব্যে পৌঁছানো যায়
        if (row == N - 1 && col == N - 1 && maze[row][col] == 1) {
            solution[row][col] = 1;
            return true;
        }

        // যদি বর্তমান স্থান নিরাপদ হয়
        if (isSafe(maze, row, col)) {
            solution[row][col] = 1; // বর্তমান স্থানকে পথের অংশ হিসাবে চিহ্নিত করুন

            // ডানদিকে যাওয়ার চেষ্টা করুন
            if (findPath(maze, row, col + 1, solution)) {
                return true;
            }

            // যদি ডানদিকে গিয়ে সমাধান না পাওয়া যায়, নিচের দিকে যাওয়ার চেষ্টা করুন
            if (findPath(maze, row + 1, col, solution)) {
                return true;
            }

            // যদি ডানদিকে বা নিচের দিকে কোনো পথ না পাওয়া যায়, ব্যাকট্র্যাক করুন
            // বর্তমান স্থানকে পথের অংশ থেকে সরিয়ে ফেলুন
            solution[row][col] = 0;
            return false;
        }

        return false; // বর্তমান স্থান নিরাপদ নয়
    }

    public static void main(String[] args) {
        RatInAMaze solver = new RatInAMaze();
        int[][] maze = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {0, 1, 0, 0},
                {1, 1, 1, 1}
        };

        solver.solveMaze(maze);

        int[][] maze2 = {
                {1, 1, 0},
                {0, 1, 1},
                {0, 0, 1}
        };
        System.out.println("\nAnother Maze:");
        solver.solveMaze(maze2);
    }
}