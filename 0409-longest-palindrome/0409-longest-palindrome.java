class Solution {
    public int longestPalindrome(String s) {
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int length=0;
        boolean bool=false;
        for(int cnt:map.values()){
            if((cnt&1)==0){
                length+=cnt;
            }else{
                length+=cnt-1;
                bool=true;
            }
        }

        if(bool) return length+1;
        return length;
    }
}