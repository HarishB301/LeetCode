class Solution {
    public int smallestNumber(int n) {
        String binary=numToBinary(n);
        return (1<<binary.length())-1;
    }

    public String numToBinary(int n){
        StringBuilder s=new StringBuilder();
        while(n>0){
            if(n%2==1){
                s.append("1");
            }
            else s.append("0");
            n>>=1;
        }
        return s.reverse().toString();
    }

        
}