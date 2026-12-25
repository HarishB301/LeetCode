class Solution {
    public int findClosestNumber(int[] nums) {
        Arrays.sort(nums);
        int num=Math.abs(nums[0]);
        int or=nums[0];
        for(int n:nums){
            if(num>=Math.abs(n)){
                or=n;
                num=Math.abs(n);
            }
        }

        return or;
    }
}