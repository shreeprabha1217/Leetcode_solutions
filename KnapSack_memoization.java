class Solution {
    public int knapsack(int W, int val[], int wt[]) {
        // code here
        if(wt.length==0)
            return 0;
        int n=wt.length;
        int[][] dp=new int[n][W+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return function(n-1,W,wt,val,dp);
        
    }
    
    public int function(int index,int weight,int[] wt,int[] val,int[][] dp){
        if(index==0){
            return wt[0]<=weight?val[0]:0;
        }
        if(dp[index][weight]!=-1){
            return dp[index][weight];
        }
        int notTake=function(index-1,weight,wt,val,dp);
        int take=Integer.MIN_VALUE;
        if(wt[index]<=weight){
            take=val[index]+function(index-1,weight-wt[index],wt,val,dp);
        }
        dp[index][weight]=Math.max(take,notTake);
        return dp[index][weight];
        
        
    }
}
