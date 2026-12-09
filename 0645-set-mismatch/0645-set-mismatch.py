class Solution:
    def findErrorNums(self, nums: list[int]) -> list[int]:
        s=set(nums)
        nums=sorted(nums)
        res=[]
        for i in range(1,len(nums)):
            if nums[i-1]==nums[i]:
                res.append(nums[i])
        res+=[i for i in range(1,len(nums)+1) if i not in s]
        return res
            
        