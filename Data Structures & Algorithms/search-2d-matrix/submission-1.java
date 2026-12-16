class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        List<Integer> list = new ArrayList<>();


        int i = 0;

        while(i < matrix.length)
        {
            int left = 0;
            int right = matrix[0].length - 1;
            while(left <= right)
            {
                int mid = left + (right - left) / 2;

                if(matrix[i][mid] > target)
                {
                    right = mid - 1;
                }
                else if(matrix[i][mid] < target)
                {
                    left = mid + 1;
                }
                else
                {
                    return true;
                }

            }
            i ++;
        }
        

        return false;
    }
}
