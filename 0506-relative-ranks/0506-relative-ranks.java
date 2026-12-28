class Solution {
    class Pair{
        int val;
        int index;
        public Pair(int v,int i){
            this.val=v;
            this.index=i;
        }
    }
    public String[] findRelativeRanks(int[] score) {
        String[] str=new String[score.length];
        PriorityQueue<Pair> q=new PriorityQueue<>((a,b)->Integer.compare(b.val,a.val)); 
        for(int h=0;h<score.length;h++){
            q.offer(new Pair(score[h],h));
        }
        int i=1;
        while(!q.isEmpty()){
            int ind=q.poll().index;
            if(i==1){
                str[ind]="Gold Medal";
            }else if(i==2){
                str[ind]="Silver Medal";
            }else if(i==3){
                str[ind]="Bronze Medal";
            }else{
                String s=String.valueOf(i);
                str[ind]=s;
            }
            i++;
        }
        return str;

        
    }
    
}