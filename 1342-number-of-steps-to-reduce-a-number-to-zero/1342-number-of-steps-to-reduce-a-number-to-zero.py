class Solution:
    def numberOfSteps(self, n: int) -> int:
        cnt=0
        while n!=0:
            if n&1:
                n=n-1
            else:
                n>>=1
            cnt+=1
        return cnt
            
        