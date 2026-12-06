class Solution:
    def singleNumber(self, nums: list[int]) -> int:
        n=len(nums)
        ones,twos=0,0
        for i in range(n):
            ones=(ones^nums[i]) & ~twos
            twos=(twos^nums[i]) & ~ones
        return ones

        