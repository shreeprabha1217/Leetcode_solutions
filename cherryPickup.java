class Solution {
    public int cherryPickup(int[][] grid) {
        int n=grid.length;
        int[][][] dp=new int[n][n][n];
        for (int[][] matrix : dp) {
            for (int[] row : matrix) {
                Arrays.fill(row, -1);
            }
        }
        return Math.max(0, solve(0, 0, 0, grid, dp));

    }

    public int solve(int r1,int c1,int r2,int[][] grid,int[][][] dp){
        int n=grid.length;
        int c2=r1+c1-r2;
        if(r1<0||r1>=n||c1<0||c1>=n||r2<0||r2>=n||c2<0||c2>=n){
            return Integer.MIN_VALUE / 2;
        }
        if(grid[r1][c1]==-1||grid[r2][c2]==-1){
            return Integer.MIN_VALUE / 2;
        }
        if (r1 == n-1 && c1 == n-1) {
            return grid[r1][c1];
        }
        if (dp[r1][c1][r2] != -1) {
            return dp[r1][c1][r2];
        }
        int path1=solve(r1+1,c1,r2+1,grid,dp);
        int path2=solve(r1+1,c1,r2,grid,dp);
        int path3=solve(r1,c1+1,r2+1,grid,dp);
        int path4=solve(r1,c1+1,r2,grid,dp);
        int maxPath = Math.max(
            Math.max(path1, path2),
            Math.max(path3, path4)
        );
        int cherries=0;
        if (r1 == r2 && c1 == c2) {
            cherries = grid[r1][c1];
        } else {
            cherries = grid[r1][c1] + grid[r2][c2];
        }
        return dp[r1][c1][r2] = cherries + maxPath;
       
    }

    
}
