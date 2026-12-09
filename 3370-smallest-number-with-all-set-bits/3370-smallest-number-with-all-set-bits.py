class Solution:
    def smallestNumber(self, n: int) -> int:

        binary=self.numToBinary(n)
        return (1<<len(binary))-1

    def numToBinary(self,n:int):
        res=[]
        while n>0:
            if n%2==1:
                res.append("1")
            else: res.append("0")
            n>>=1
        return "".join(res[::-1])

        