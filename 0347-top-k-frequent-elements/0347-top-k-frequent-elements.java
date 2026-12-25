class Solution {
    class Pair{
        int num;
        int freq;
        public Pair(int n,int i){
            this.num=n;
            this.freq=i;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map= new HashMap<>();
         PriorityQueue<Pair> q=new PriorityQueue<>((a,b)->{
            if(a.freq!=b.freq){
                return Integer.compare(a.freq,b.freq);
            }
            return Integer.compare(a.num,b.num);
        });
        int arr[]=new int[k];
        for(int num:nums){
            if(!map.containsKey(num)){
                map.put(num,1);
            }else{
                map.put(num,map.get(num)+1);
            }
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            q.offer(new Pair(entry.getKey(),entry.getValue()));
            if(q.size()>k){
                q.poll();
            }
        }

        int i=0;
        while(!q.isEmpty()){
            arr[i]=q.poll().num;
            i++;
        }

        return arr;
    }
}