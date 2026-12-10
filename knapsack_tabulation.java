
class Solution {
    public int knapsack(int W, int val[], int wt[]) {

        if (wt.length == 0)
            return 0;

        int n = wt.length;
        int[][] dp = new int[n][W + 1];

        for (int w = wt[0]; w <= W; w++) {
            dp[0][w] = val[0];
        }

        for (int i = 1; i < n; i++) {
            for (int w = 0; w <= W; w++) {

                int notTake = dp[i - 1][w];

                int take = Integer.MIN_VALUE;

                if (wt[i] <= w) {
                    take = val[i] + dp[i - 1][w - wt[i]];
                }

                dp[i][w] = Math.max(take, notTake);
            }
        }

        return dp[n - 1][W];
    }
}
