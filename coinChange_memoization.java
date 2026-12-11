class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
    int ans = function(n-1, coins, amount, dp);
    return ans >= (int)1e9 ? -1 : ans;
    }

    public int function(int index,int[] coins,int amount, int[][] dp){
        if(index==0){
            if(amount%coins[index]==0)
                return amount/coins[index];
            return (int)1e9;
        }
        if(dp[index][amount]!=-1)
            return dp[index][amount];
        int notTake=function(index-1,coins,amount,dp);
        int take=(int)1e9;
        if(coins[index]<=amount){
            take=1+function(index,coins,amount-coins[index],dp);
        }
        return dp[index][amount]=Math.min(take,notTake);
    }
}
