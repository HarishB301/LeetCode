class Solution {
    class Pair {
        char ch;
        int freq;

        public Pair(char n, int f) {
            this.ch = n;
            this.freq = f;
        }
    }

    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        PriorityQueue<Pair> q = new PriorityQueue<>(
                (a, b) -> a.freq != b.freq ? Integer.compare(b.freq, a.freq) : Integer.compare((a.ch)-'0', b.ch-'0'));

        for (char num : s.toCharArray()) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Character, Integer> e : map.entrySet()) {
            char n = e.getKey();
            int c = e.getValue();
            q.offer(new Pair(n, c));
        }
        String str="";
        while (!q.isEmpty()) {
            Pair cur = q.poll();
            int fre = cur.freq;
            while(fre-->0){
                str+=cur.ch;
            }
           
        }
        return str;
    }
}