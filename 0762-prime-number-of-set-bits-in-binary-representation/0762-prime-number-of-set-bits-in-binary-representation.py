import math
class Solution:
    def countPrimeSetBits(self, left: int, right: int) -> int:
        cnt=0
        for i in range(left,right+1):
            bits=i.bit_count()
            if self.is_prime(bits):
                cnt+=1
        return cnt


    def is_prime(self,n: int) -> bool:
        if n <= 1:
            return False
        if n <= 3:
            return True
        # Eliminate multiples of 2 and 3 early
        if n % 2 == 0 or n % 3 == 0:
            return False
        
        # Check factors of the form 6k ± 1 up to sqrt(n)
        for i in range(5, math.isqrt(n) + 1, 6):
            if n % i == 0 or n % (i + 2) == 0:
                return False
        return True
        