class Solution {
    public int cherryPickup(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][][] dp=new int[m][n][n];
        for (int[][] matrix : dp) {
            for (int[] row : matrix) {
                Arrays.fill(row, -1);
            }
        }
        return Math.max(0,function(0,0,n-1,grid,dp));
    }

    public int function(int i1,int j1,int j2,int[][] grid,int[][][] dp){
        int m = grid.length;
        int n = grid[0].length;
        if(i1>=m||j1<0||j1>=n||j2<0||j2>=n){
            return Integer.MIN_VALUE/2;
        }
        if(i1==m-1){
            if(j1==j2){
                return grid[i1][j1];
            }else{
                return grid[i1][j1]+grid[i1][j2];
            }
        }
        if(dp[i1][j1][j2]!=-1){
            return dp[i1][j1][j2];
        }
        int maxPath = Integer.MIN_VALUE / 2;
   for (int d1 = -1; d1 <= 1; d1++) {
            for (int d2 = -1; d2 <= 1; d2++) {

                int path = function(
                    i1+1,
                    j1+d1,
                    j2+d2,
                    grid,
                    dp
                );

                maxPath = Math.max(maxPath, path);
            }
        }

        int cherries=0;
        if(j1==j2){
            cherries=grid[i1][j1];
        }else{
            cherries=grid[i1][j1]+grid[i1][j2];
        }
        return dp[i1][j1][j2]=maxPath+cherries;


    }
}
