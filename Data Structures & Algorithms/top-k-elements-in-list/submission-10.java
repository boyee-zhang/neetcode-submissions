class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        int[] res = new int [k];
        List<int[]> list = new ArrayList<>();
        int[] freqs = new int[2001];
        int OFFSET = 1000;

        for(int num : nums)
        {
            freqs[num + OFFSET] ++;
        }

        for(int i = 0; i < 2001; i ++)
        {   
            if(freqs[i] != 0)
            list.add(new int[] {freqs[i],i - OFFSET});
        }

        list.sort((a,b) -> Integer.compare(b[0],a[0]));

        for(int i = 0; i < k ; i ++)
        {
            res[i] = list.get(i)[1];
        }

        return res;
    }
}
