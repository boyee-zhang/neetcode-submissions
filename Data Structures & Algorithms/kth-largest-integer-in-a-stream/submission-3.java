class KthLargest {

    PriorityQueue<Integer> pq = new PriorityQueue<>();
    private int limit;
    public KthLargest(int k, int[] nums) {
        limit = k;

        for(int num : nums)
        {
            pq.add(num);

            if(pq.size() > limit)
            {
                pq.poll();
            }
        }
    }
    
    public int add(int val) {
        pq.add(val);

        if(pq.size() > limit)
        {
            pq.poll();
        }

        return pq.peek();
    }
}
