class Solution {
    public int[] numberGame(int[] nums) {
        int n=nums.length;
        int[] arr=new int[n];
        PriorityQueue<Integer> q=new PriorityQueue<>();
        for(int num:nums) q.offer(num);
        int i=0;
        while(!q.isEmpty()){
            int first=q.poll();
            int sec=q.poll();
            arr[i++]=sec;
            arr[i++]=first;
        }
        return arr;
    }
}