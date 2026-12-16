class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int pivot = nums[right];

        int res = -1;
        while(left <= right)
        {
            int mid = left + (right - left) / 2;

            if(pivot < nums[mid])
            {
                left = mid + 1;
            }
            else
            {
                res = mid;
                right = mid - 1;
            }
        }

        return nums[res];
    }
}
