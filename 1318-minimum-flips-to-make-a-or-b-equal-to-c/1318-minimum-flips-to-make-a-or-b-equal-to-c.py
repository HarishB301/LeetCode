class Solution:
    def minFlips(self, a: int, b: int, c: int) -> int:
        flips=0
        first=(a|b)^c
        second=(a&b)&first
        return self.count(first)+self.count(second)

        

    def count(self,N:int)->int:
        cnt=0
        while N!=0:
            N=N&(N-1)
            cnt+=1
            
        return cnt