class Solution {
    public String finalString(String s) {
        String res="";

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='i'){
                  res=reverse(res);
            }else{
                res+=s.charAt(i);
            }
        }
        return res;
        
    }

    public String reverse(String s){
        StringBuilder st=new StringBuilder(s);
        return st.reverse().toString();
    }
}