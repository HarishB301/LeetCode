class Solution:
    def sortByBits(self, arr: list[int]) -> list[int]:
        
        for i in range(1,len(arr)):
            key=arr[i]
            j=i-1
            Key_bits=key.bit_count()
            

            while j>=0 and (arr[j].bit_count()>Key_bits or (arr[j].bit_count()==Key_bits and arr[j]>key)):
                arr[j+1]=arr[j]
                j-=1
               
            arr[j+1]=key

        
        return arr
        