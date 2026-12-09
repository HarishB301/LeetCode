class Solution:
    def findMaxConsecutiveOnes(self, nums: list[int]) -> int:
        cnt=0
        ones=float('-inf')
        for i in range(len(nums)):
            if nums[i]:
                cnt+=1
                ones=max(ones,cnt)
            else: cnt=0
        return ones if ones!=float('-inf') else 0
