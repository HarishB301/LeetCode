class Solution {

    class Pair {
        int num;
        int diff;

        public Pair(int num, int diff) {
            this.num = num;
            this.diff = diff;
        }
    }

    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Pair> q = new PriorityQueue<>((a, b) -> {
            if (a.diff != b.diff) {
                return Integer.compare(b.diff, a.diff);
            }
            return Integer.compare(b.num, a.num);
        });

        for (int num : arr) {
            q.offer(new Pair(num, Math.abs(num - x)));
            if (q.size() > k) {
                q.poll(); 
            }
        }

        List<Integer> list = new ArrayList<>();
        while (!q.isEmpty()) {
            list.add(q.poll().num);
        }

        Collections.sort(list);
        return list;
    }
}