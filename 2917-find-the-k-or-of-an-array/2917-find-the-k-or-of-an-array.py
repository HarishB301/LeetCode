class Solution:
    def findKOr(self, nums: List[int], k: int) -> int:
        ans=0
        for i in range(0,32):
            cnt=0

            for j in range(len(nums)):
                if (nums[j]&1)==1:
                    cnt+=1
                nums[j]=(nums[j]>>1)
            
                
            if cnt>=k:
                ans+=(1<<i)
                continue
        return ans

        