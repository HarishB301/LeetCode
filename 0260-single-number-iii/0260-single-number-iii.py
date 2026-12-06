class Solution:
    def singleNumber(self, nums: list[int]) -> list[int]:
        xor,n,b1,b2=0,len(nums),0,0
        for i in range(n):
            xor=xor^nums[i]
        right=(xor&xor-1)^xor
        for i in range(n):
            if right&nums[i]:
                b1=b1^nums[i]
            else:
                b2=b2^nums[i]
        return [b1,b2]

        