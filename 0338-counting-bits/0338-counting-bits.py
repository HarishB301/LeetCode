class Solution:
    def countBits(self, n: int) -> list[int]:
        res=[0]*(n+1)
        for i in range(1,n+1):
            res[i]=self.count_bits(i)
        return res


    def count_bits(self,n:int)->int:
        cnt=0
        while n!=0:
            n=n&(n-1)
            cnt+=1
        
        return cnt

        

        