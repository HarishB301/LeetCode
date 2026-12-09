class Solution:
    def shuffle(self, nums: List[int], n: int) -> List[int]:
        l=len(nums)
        res=[0]*l
        i,j,k=0,int(l/2),0
        while(j<l and i<n):
            res[k]=nums[i]
            k+=1
            i+=1
            res[k]=nums[j]
            k+=1
            j+=1
        return res
        


        