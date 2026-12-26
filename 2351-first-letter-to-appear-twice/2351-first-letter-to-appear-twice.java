class Solution {
    public char repeatedCharacter(String s) {
        Map<Character,Integer> map =new LinkedHashMap<>();

        for(char ch:s.toCharArray()){
            if(!map.containsKey(ch)){
                map.put(ch,1);
            }
            else{
                map.put(ch,map.get(ch)+1);
            }
            if(map.get(ch)==2){
                return ch;
            }
        }
        
        return s.charAt(0);
    }
}