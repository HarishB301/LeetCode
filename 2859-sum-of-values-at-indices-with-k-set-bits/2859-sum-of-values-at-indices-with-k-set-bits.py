class Solution:
    def sumIndicesWithKSetBits(self, nums: List[int], k: int) -> int:
        sum=0
        for i in range(0,len(nums)):
            if i.bit_count()==k:
                sum+=nums[i]
        return sum

        