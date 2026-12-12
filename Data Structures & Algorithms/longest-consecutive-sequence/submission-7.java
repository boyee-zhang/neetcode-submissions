class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        int left = 0;
        int n = nums.length;
        Arrays.sort(nums);
        
        while(left < n)
        {
            
                int checkpoint = left;
                int dup = 0;

                while(left + 1 < n && (nums[left + 1] - nums[left] == 1 || nums[left + 1] == nums[left]))
                {
                    
                    if(left + 1 < n && nums[left + 1] == nums[left])
                    {
                        dup ++;
                    }
                    left ++;
                }
                
                longest = Math.max(longest, left - checkpoint + 1 - dup);
            
            left ++;
        }

        return longest;
    }
}
