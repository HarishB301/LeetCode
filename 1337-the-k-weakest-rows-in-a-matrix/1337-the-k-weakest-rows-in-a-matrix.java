class Solution {
    class Pair{
        int Rno;
        int ones;
        public Pair(int r,int o){
            this.Rno=r;
            this.ones=o;
        }
    }
    public int[] kWeakestRows(int[][] mat, int k) {
        int[] ans=new int[k];
        PriorityQueue<Pair> q =new PriorityQueue<>((a,b)->{
            if(a.ones!=b.ones){
                return Integer.compare(a.ones,b.ones);
            }
            return Integer.compare(a.Rno,b.Rno);
        });
        for(int i=0;i<mat.length;i++){
            q.offer(new Pair(i,count(mat[i])));
        }
        for(int i=0;i<k;i++){
             ans[i]=q.poll().Rno;
        }
        return ans;
    }

    public int count(int[] arr){
        int cnt=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1) cnt+=1;
        }
        return cnt;
    }
}