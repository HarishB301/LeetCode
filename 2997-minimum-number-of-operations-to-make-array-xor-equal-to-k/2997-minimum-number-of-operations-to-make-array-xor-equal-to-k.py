class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        flips=0
        for i in range(32):
            ones=0
            for j in range(len(nums)):
                if nums[j]&1==1:
                    ones+=1
                
                nums[j]=nums[j]>>1
                
            k_bit=k&1
            if (ones%2)!=k_bit:
                flips+=1

            k>>=1
        return flips


                
            




      


        