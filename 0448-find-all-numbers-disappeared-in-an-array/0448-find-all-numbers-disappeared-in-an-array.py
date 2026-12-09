class Solution:
    def findDisappearedNumbers(self, nums: list[int]) -> list[int]:
       s=set(nums)
       return [i for i in range(1,len(nums)+1) if i not in s]
        