class Solution:
    def hammingDistance(self, x: int, y: int) -> int:
        res=x^y
        cnt=0
        while res!=0:
            res=res&(res-1)
            cnt+=1
        return cnt
        