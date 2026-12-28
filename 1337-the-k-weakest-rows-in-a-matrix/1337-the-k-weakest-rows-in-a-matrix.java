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
        int i=0,j=arr.length-1;
        while(i<=j){
            int mid=i+((j-i)>>1);
            if(arr[mid]==1){
                i=mid+1;
            }else{
                j=mid-1;
            }
        }
        return i;
    }
}