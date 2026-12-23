class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> Integer.compare(b,a));

        for(int num : stones)
        {
            pq.add(num);
        }

        while(!pq.isEmpty())
        {
            if(pq.size() == 1)
            {
                return pq.poll();
            }

            int x = pq.poll();
            int y = pq.poll();

            if(x != y)
            {
                pq.add(Math.abs(x - y));
            }
        }

        return 0;
    }
}
