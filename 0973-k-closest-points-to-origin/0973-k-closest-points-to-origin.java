class Solution {
    class Pair{
        int[] xy;
        double dist;
        public Pair(int[] x,double d){
            this.xy=x;
            this.dist=d;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> q =new PriorityQueue<>((a,b)->Double.compare(b.dist,a.dist));

        for(int[] arr:points){
           double d=distance(arr);
           q.offer(new Pair(arr,d));
           if(q.size()>k){
               q.poll();
           }
        }
        int[][] ans=new int[k][2];
        int i=0;
        while(!q.isEmpty()){
            Pair curr=q.poll();
            ans[i][0]=curr.xy[0];
            ans[i][1]=curr.xy[1];
            i++;
        }
        return ans;
    }

    public double distance(int[] arr){
        int x=arr[0];
        int y=arr[1];
        return Math.sqrt(x*x+y*y);
    }
}