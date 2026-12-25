class Solution {

    class Pair{
        int num;
        int idx;
        public Pair(int n,int i){
            this.num=n;
            this.idx=i;
        }
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> list = new ArrayList<>();

        PriorityQueue<Pair> q=new PriorityQueue<>((a,b)->{
            if(a.idx!=b.idx){
                return Integer.compare(b.idx,a.idx);
            }
            return Integer.compare(b.num,a.num);
        });
        for(int i=0;i<arr.length;i++){
            q.add(new Pair(arr[i],Math.abs(arr[i]-x)));
            if(q.size()>k){
                q.poll();
            }
        }

        while(!q.isEmpty()){
            list.add(q.poll().num);
        }
        Collections.sort(list);
        return list;
    }
}