class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> p=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++){
            p.offer(stones[i]);
        }
        while(p.size()>1){
            int first=p.poll();
            int second=p.poll();
            if(first!=second){
                p.offer(first-second);
            }
        }
        return p.isEmpty()?0:p.poll();

    }
}
