class Solution:
    def findArray(self, pref: list[int]) -> list[int]:
        n=len(pref)
        if n==1: return pref
        res=[0]*n
        res[0]=pref[0]
        for i in range(1,n):
            res[i]=pref[i-1]^pref[i]
        return res
        