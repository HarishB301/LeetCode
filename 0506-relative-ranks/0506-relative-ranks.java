class Solution {
    public String[] findRelativeRanks(int[] score) {
        String[] str=new String[score.length];
        PriorityQueue<Integer> q=new PriorityQueue<>((a,b)->Integer.compare(b,a)); 
        Map<Integer,String> map=new LinkedHashMap<>();
        for(int num:score){
            q.offer(num);
        }
        int i=0;
        while(!q.isEmpty()){
            int num=q.poll();
            if(i==0){
                map.put(num,"Gold Medal");
            }else if(i==1){
                map.put(num,"Silver Medal");
            }else if(i==2){
                map.put(num,"Bronze Medal");
            }else{
                String s=String.valueOf(i+1);
                map.put(num,s);
            }
            i++;
        }
        for(int k=0;k<score.length;k++){
            str[k]=map.get(score[k]);
        }
        return str;

        
    }
    
}