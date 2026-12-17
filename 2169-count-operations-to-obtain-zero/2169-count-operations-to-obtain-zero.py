class Solution:
    def countOperations(self, n1: int, n2: int) -> int:
        cnt=0
        while n1!=0 and n2!=0:
            if n1>=n2:
                n1=n1-n2
            else:
                n2=n2-n1
            cnt+=1
        return cnt

        