class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> q= new PriorityQueue<>((a,b)->b-a);
        for(int num:stones) q.offer(num);
        while(q.size()>1){
            int y=q.poll();
            int x=q.poll();
            if(x<y){
                q.offer(y-x);
            }
        }
        return q.size()==0 ? 0 : q.peek();


    }
}