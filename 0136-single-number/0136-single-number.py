class Solution:
    def singleNumber(self, nums: list[int]) -> int:
        n=len(nums)
        if n==1: return nums[0]
        ans=0
        for i in range(n):
            ans=ans^nums[i]
        return ans


        