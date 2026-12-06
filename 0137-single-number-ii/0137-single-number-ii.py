class Solution:
    def singleNumber(self, nums: list[int]) -> int:
        n=len(nums)
        nums=sorted(nums)
        for i in range(1,n,3):
            if nums[i-1]!=nums[i]:
                return nums[i-1]
        return nums[n-1]

        