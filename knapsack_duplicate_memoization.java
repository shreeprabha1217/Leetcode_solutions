class Solution {
    public int knapSack(int val[], int wt[], int capacity) {
        // code here
        int n=wt.length;
        int[][] dp=new int[n][capacity+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return function(n-1,wt,val,capacity,dp);
    }
    
    public int function(int index,int wt[],int val[],int capacity,int[][] dp){
        if(index==0){
            return (capacity/wt[index])*val[0];
        }
        if(dp[index][capacity]!=-1){
            return dp[index][capacity];
        }
        int notTake=function(index-1,wt,val,capacity,dp);
        int take=0;
        if(wt[index]<=capacity){
            int remaining=function(index,wt,val,capacity-wt[index],dp);
            take=val[index]+remaining;
        }
        return dp[index][capacity]=Math.max(take,notTake);
    }
}
