class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] dp=new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }
        boolean[][] visited=new boolean[m][n];
        int ans = Integer.MAX_VALUE;

        for (int j = 0; j < n; j++) {
            ans = Math.min(ans, function(m - 1, j, matrix, dp,visited));
        }

        return ans;

    }

    public int function(int row,int col,int[][] matrix,int[][] dp,boolean[][] visited){
        int m=matrix.length;
        int n=matrix[0].length;
        if(col<0||col>=n){
            return Integer.MAX_VALUE;
        }
        if(row==0){
            return matrix[0][col];
        }
        if(visited[row][col]){
            return dp[row][col];
        }
        int straight=function(row-1,col,matrix,dp,visited);
        int rightUp=function(row-1,col+1,matrix,dp,visited);
        int leftUp=function(row-1,col-1,matrix,dp,visited);
        dp[row][col] = matrix[row][col] +
            Math.min(straight, Math.min(rightUp, leftUp));

        visited[row][col] = true;

        return dp[row][col];
    }
}
