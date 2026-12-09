class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        x=0
        for num in nums:
            x^=num
        return (x^k).bit_count()