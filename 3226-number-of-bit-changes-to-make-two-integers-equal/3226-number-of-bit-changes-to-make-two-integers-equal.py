class Solution:
    def minChanges(self, n: int, k: int) -> int:
        cnt=0
        for i in range(0,32):
            first_bit=n&1
            second_bit=k&1

            if first_bit==0 and second_bit==1:
                return -1
            
            if first_bit==1 and second_bit==0:
                cnt+=1
            
            n>>=1
            k>>=1
        return cnt
            
        