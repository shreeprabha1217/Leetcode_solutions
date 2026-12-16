class Solution {
    public int cutRod(int[] price) {
        // code here
        int n=price.length;
        int[][] dp=new int[n][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return function(price,dp,n-1,n);
    }
    
    public int function(int[] price,int[][] dp, int index,int len){
        if(index==0){
            return len*price[0];
        }
        if(dp[index][len]!=-1){
            return dp[index][len];
        }
        int notTake=0+function(price,dp,index-1,len);
        int take=0;
        int pieceLength=index+1;
        if(pieceLength<=len){
            take=price[index]+function(price,dp,index,len-pieceLength);
        }
        return dp[index][len]=Math.max(take,notTake);
    }
}
