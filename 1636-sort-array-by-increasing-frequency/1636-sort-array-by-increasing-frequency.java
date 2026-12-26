class Solution {
    class Pair{
        int num;
        int freq;
        public Pair(int n,int f){
            this.num=n;
            this.freq=f;
        }
    }
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        PriorityQueue<Pair> q =new PriorityQueue<>((a,b)-> a.freq!=b.freq ? Integer.compare(a.freq,b.freq):Integer.compare(b.num,a.num));

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
       for(Map.Entry<Integer,Integer> e:map.entrySet()){
            int n=e.getKey();
            int c=e.getValue();
            q.offer(new Pair(n,c));
       }
       int i=0;
       while(!q.isEmpty()){
        Pair cur=q.poll();
        int fre=cur.freq;
        while(fre>0){
            nums[i]=cur.num;
            fre--;
            i++;
        }
       }
       return nums;

    }
}