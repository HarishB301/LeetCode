class Solution {
    public int longestPalindrome(String s) {
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int length=0;
        boolean bool=false;
        for(Map.Entry<Character,Integer> e:map.entrySet()){
            if((e.getValue()&1)==0){
                length+=e.getValue();
            }else{
                length+=e.getValue()-1;
                bool=true;
            }
        }

        if(bool) return length+1;
        return length;
    }
}