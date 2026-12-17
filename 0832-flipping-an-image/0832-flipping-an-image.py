class Solution:
    def flipAndInvertImage(self, image: list[list[int]]) -> list[list[int]]:


        for i in range(len(image)):
            first,last=0,len(image[0])-1
            while(first<last):
                one= 1 if image[i][first] else 0
                two= 1 if image[i][last] else 0
                image[i][first]= 0 if one else 1
                image[i][last]=0 if two else 1
                image[i][first],image[i][last]=image[i][last],image[i][first]
                first+=1
                last-=1
            if first==last:
                image[i][first]= 0 if image[i][first] else 1
            
        return image

                 
        