class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(
                (long) a[0] * a[0] + (long) a[1] * a[1],
                (long) b[0] * b[0] + (long) b[1] * b[1]
            )
        );
        
        for(int[] p : points)
        {
            pq.add(p);
        }

        int[][] res = new int[k][2];

        for(int i = 0; i < k; i ++)
        {
            res[i] = pq.poll();
        }

        return res;
    }
}
