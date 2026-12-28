class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int m=matrix.length;

        PriorityQueue<Integer> q = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        int i=0,j=0;

        for(i=0;i<m;i++){
            for(j=0;j<m;j++){
                 q.offer(matrix[i][j]);
                 if(q.size()>k){
                    q.poll();
                 }
            }
        }
        
        return q.peek();
    }
}