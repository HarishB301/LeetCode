class Solution:
    def numSteps(self, s: str) -> int:
        N=self.BinaryToNum(s)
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


    def BinaryToNum(self,s:str)->int:
        len1=len(s)-1
        pow=0
        num=0
        for i in range(len1,-1,-1):
            num=num+(int(s[i])*(1<<pow))
            pow+=1
        return num
        