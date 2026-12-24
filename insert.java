class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int i=0;
        int n=intervals.length;
        int[][] res=new int[n+1][2];
        int k=0;
        while(i<n&&intervals[i][1]<newInterval[0]){
            res[k++]=intervals[i];
            i++;
        }
        while(i<n&&intervals[i][0]<=newInterval[1]){
            newInterval[0]=Math.min(newInterval[0],intervals[i][0]);
            newInterval[1]=Math.max(newInterval[1],intervals[i][1]);
            i++;
        }
        res[k++]=newInterval;
        while(i<n){
            res[k++]=intervals[i];
            i++;
        }
        return Arrays.copyOf(res,k);
    }
}
