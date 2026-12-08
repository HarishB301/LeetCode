class Solution:
    def hasAlternatingBits(self, n: int) -> bool:
        while n!=0:
            num1=n&1
            n=n>>1
            num2=n&1
            if num1==num2:
                return False
        return True


        