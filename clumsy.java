class Solution {
    public Integer clumsy(int n) {
      int cur=n;
      n--;
      int op=0;
      int result=0;
      while(n>0){
        if(op%4==0){
            cur*=n;
        }
        else if(op%4==1){
            cur/=n;
        }
        else if (op % 4 == 2) {
                result += cur;
                cur = n;
            }
            else {
                result += cur;
                cur = -n;
            }
        n--;
        op++;
      }
      return result+cur;
    }
}
