class KthLargest {

PriorityQueue<Integer> pq ;
int  k ;
    public KthLargest(int k, int[] arr) {
        pq = new PriorityQueue<>();
        this.k = k;
        for(int i: arr){
            pq.add(i);
            
        }
        while(pq.size()>k) pq.poll();


        
    }
    
    public int add(int val) {
        pq.offer(val);
        if(pq.size()>k) pq.poll();
        return pq.peek();
    }
}
