class Solution {
    public int firstUniqChar(String s) {
       int[] arr=new int[128];

       for(int i=0;i<s.length();i++){
         arr[s.charAt(i)-'0']++;
       }
    
        for(int i=0;i<s.length();i++){
           if(arr[s.charAt(i)-'0']==1){
            return i;
           }
        }

        return -1;

    }
}