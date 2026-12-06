class Solution:
    def minBitFlips(self, start: int, goal: int) -> int:
        cnt=0
        n=goal^start
        while n!=0:
            n=n&(n-1)
            cnt+=1
        return cnt
        