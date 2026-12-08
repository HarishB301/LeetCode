class Solution:
    def evenOddBit(self, n: int) -> list[int]:
        even,odd,cnt=0,0,0
        while n!=0:
            bit=n&1
            if bit==1:
                if not cnt&1:
                    even+=1
                else: odd+=1
            n=n>>1
            cnt+=1
        return [even,odd]

        