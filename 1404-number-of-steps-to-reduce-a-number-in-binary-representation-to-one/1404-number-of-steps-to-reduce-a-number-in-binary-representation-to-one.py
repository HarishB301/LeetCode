class Solution:
    def numSteps(self, s: str) -> int:
        N=int(s,2)
        if N==1:
            return 0
        
        cnt=0
        while N!=1:
            if N%2==0:
                N=N>>1
            else:
                N=N+1
            cnt+=1
        return cnt


  