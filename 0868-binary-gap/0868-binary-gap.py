class Solution:
    def binaryGap(self, n: int) -> int:
        if n.bit_count()==1 or n.bit_count()==0:
            return 0
        
        max1,cnt,flag=0,1,False
        while n!=0:
            if n&1:
                if flag:
                    max1=max(max1,cnt)
                cnt=1
                flag=True
            elif flag:
                cnt+=1
           
            n>>=1
            

            
        return max1


        
        