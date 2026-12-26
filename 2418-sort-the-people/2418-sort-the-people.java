class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        Map<Integer,String> map=new TreeMap<>(Collections.reverseOrder());

        for(int i=0;i<names.length;i++){
            map.put(heights[i],names[i]);
        }
        String[] str=new String[names.length];
        int i=0;
        for(Map.Entry<Integer,String> e:map.entrySet()){
             str[i]=e.getValue();
             i++;
        }
        return str;

    }
}