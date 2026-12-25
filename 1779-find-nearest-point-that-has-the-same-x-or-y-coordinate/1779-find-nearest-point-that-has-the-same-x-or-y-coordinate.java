class Solution {
    class Pair{
        int ind;
        int dist;
        public Pair(int x,int d){
            this.ind=x;
            this.dist=d;
        }
    }
    public int nearestValidPoint(int x, int y, int[][] points) {
        PriorityQueue<Pair> q =new PriorityQueue<>((a,b)-> a.dist!=b.dist ? Integer.compare(a.dist,b.dist):Integer.compare(a.ind,b.ind));

        for(int i=0;i<points.length;i++){
            if(points[i][0]==x || points[i][1]==y){
                int d=Math.abs(points[i][0]-x)+Math.abs(points[i][1]-y);
                q.offer(new Pair(i,d));
            }
           
        }

        return q.isEmpty() ? -1 : q.peek().ind;
        
    }
}