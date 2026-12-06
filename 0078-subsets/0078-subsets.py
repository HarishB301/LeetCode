class Solution:
    def subsets(self, nums: list[int]) -> list[list[int]]:
        ans=[[]]
        n=len(nums)
        subset=1<<n
        for num in range(1,subset):
            list=[]
            for i in range(0,n):
                if num&(1<<i):
                    list.append(nums[i])
            ans.append(list)
        return ans
        