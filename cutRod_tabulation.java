class Solution {
    public int cutRod(int[] price) {
        // code here
        int n=price.length;
        int[][] dp=new int[n][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        for(int p=0;p<=price.length;p++){
            dp[0][p]=p*price[0];
        }
        for(int i=1;i<n;i++){
             int pieceLength=i+1;
            for(int len=0;len<=n;len++){
                int notTake=0+dp[i-1][len];
                int take=0;
               
                if(pieceLength<=len){
                    take=price[i]+dp[i][len-pieceLength];
                }
                dp[i][len]=Math.max(take,notTake);
            }
        }
        return dp[n-1][n];
    }
}
