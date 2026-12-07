class Solution:
    def divide(self, dividend: int, divisor: int) -> int:
        if dividend==divisor:
            return 1
        sign=True # +ve
        if dividend>=0 and divisor<0:
            sign=False
        if dividend<0 and divisor>0:
            sign=False
        
        n,d,ans=abs(dividend),abs(divisor),0
        while n>=d:
            cnt=0
            while n>=(d<<(cnt+1)):
                cnt+=1
            ans+=1<<cnt
            n-=(d<<cnt)
        
        if ans>=(1<<31) and sign==True:
            return (1<<31)-1
        if ans>=(1<<31) and sign==False:
            return -1<<31
        
        return ans if sign==True else -ans



        
        