class Solution {
    int[][] dp;
    public int findTargetSumWays(int[] nums, int target) {
        int sum=0;
        for(int n:nums){
            sum+=n;
        }
        if(Math.abs(target)>sum){
            return 0;
        }
        dp = new int[nums.length][2 * sum + 1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return function(nums.length-1,target,nums,sum);

    }

    public int function(int index,int target,int[] nums,int offset){
        if(index < 0) {
            return target == 0 ? 1 : 0;
        }
        if(target < -offset || target > offset) {
        return 0;
        }
        if(dp[index][target + offset]!= -1) {
            return dp[index][target + offset];
        }
        int positive=function(index-1,target-nums[index],nums,offset);
        int negative=function(index-1,target+nums[index],nums,offset);
        return dp[index][target+offset]=negative+positive;
    }
}
