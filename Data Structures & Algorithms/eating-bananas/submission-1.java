class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        long right = 0;

        for(int p : piles)
        {
            right += p;
        }
        long left = 1;

        long res = -1;

        while(left <= right)
        {
            long mid = left +(right - left) / 2;

            if(eat(piles,h,mid))
            {
                res = mid;
                right = mid - 1;
            }
            else
            {
                left = mid + 1;
            }
        }

        return (int)res;
    }

    private boolean eat(int[] piles, int h, long speed)
    {
        int count = 0;

        for(int p : piles)
        {
            count += p / speed;

            if(p % speed != 0)
            {
                count ++;
            }
        }

        return count <= h;
    }
}
