class Solution {
    int max=0;
    public int longCommSubstr(String s1, String s2) {
        // code here
        int n1=s1.length();
                int n2=s2.length();
                int[][] dp=new int[n1+1][n2+1];

                for(int[] row:dp){
                    Arrays.fill(row,-1);
                }
               for(int i=1; i<=n1; i++) {
                   for(int j=1; j<=n2; j++) {
                       function(i,j,s1,s2,dp);
                   }
               }

               return max;
    }
    public int function(int ind1,int ind2,String text1,String text2,int[][] dp){
            if(ind1==0||ind2==0){
                return 0;
            }
            if(dp[ind1][ind2]!=-1)
                return dp[ind1][ind2];
            if(text1.charAt(ind1-1)==text2.charAt(ind2-1)){
            dp[ind1][ind2] =
            1 + function(ind1-1, ind2-1, text1, text2, dp);
            max=Math.max(max, dp[ind1][ind2]);
    }else {
                 dp[ind1][ind2] = 0;
             }
            return dp[ind1][ind2];
        }
}
