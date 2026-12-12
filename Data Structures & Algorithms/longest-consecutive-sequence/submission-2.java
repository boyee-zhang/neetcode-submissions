class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;

        HashSet<Integer> set = new HashSet<>();

        for(int num : nums)
        {
            set.add(num);
        }

        
        for(int num : set)
        {
            if(!set.contains(num - 1))
            {
                int count = 0;

                while(set.contains(num))
                {
                    num ++;
                    count ++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
