class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq  = new PriorityQueue<>(Collections.reverseOrder());
        for(int i:stones){
            pq.add(i);

        }

        while(pq.size()>1){
            int a = pq.poll();
            int b = pq.poll();
            if(a==b) continue;
            else if(a<b) pq.add(b-a);
            else pq.add(a-b);
        }

        return pq.isEmpty() ? 0 : pq.poll();
    }
}
