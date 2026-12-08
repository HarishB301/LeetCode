class Solution {
    public int[] countBits(int n) {
        int[] arr=new int[n+1];
        arr[0]=0;
        for(int i=1;i<=n;i++){
            arr[i]=count_bits(i);
        }
        return arr;
    }
    public int count_bits(int n){
        int cnt=0;
        while(n!=0){
            n=n&n-1;
            cnt++;
        }
        return cnt;
    }
}