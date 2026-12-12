class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length;

        int[] leftPre = new int [n];
        int[] rightPre = new int [n];

        int cur = 1;
        for(int i = 0; i < n; i ++)
        {
            leftPre[i] = cur;
            cur = cur * nums[i];
        }

        cur = 1;
        for(int i = n - 1; i >= 0; i --)
        {
            rightPre[i] = cur;
            cur = cur * nums[i];
        }

        int[] res = new int [n];
        for(int i = 0; i < n ; i ++)    
        {
            res[i] = leftPre[i] * rightPre[i];
        }

        // System.out.println(leftPre[0]);
        // System.out.println()

        return res;
    }
}  
