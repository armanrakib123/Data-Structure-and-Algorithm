class Knapsack2 {
    static int[][] dp = new int[100][100];

    static int knapSack(int W, int wt[], int val[], int n) {
        if (n == 0 || W == 0) return 0;

        if (dp[n][W] != -1) return dp[n][W];

        if (wt[n-1] > W) {
            dp[n][W] = knapSack(W, wt, val, n-1);
        } else {
            dp[n][W] = Math.max(
                    val[n-1] + knapSack(W - wt[n-1], wt, val, n-1),
                    knapSack(W, wt, val, n-1)
            );
        }
        return dp[n][W];
    }

    public static void main(String args[]) {
        int val[] = {60, 100, 120};
        int wt[]  = {10, 20, 30};
        int W = 50;
        int n = val.length;


        for (int i=0; i<100; i++)
            for (int j=0; j<100; j++)
                dp[i][j] = -1;

        System.out.println(knapSack(W, wt, val, n));
    }
}