class Solution {
    public int evalRPN(String[] tokens) {
        
        Deque<Integer> nums = new ArrayDeque<>();

        for(String token : tokens)
        {
            if(token.equals("+"))
            {
                int second = nums.pop();
                int first = nums.pop();

                nums.push(first + second);
            }
            else if(token.equals("-"))
            {
                int second = nums.pop();
                int first = nums.pop();
                                // System.out.println(second);
                                // System.out.println(first);

                nums.push(first - second);

                // System.out.println(nums.peek());
            }
            else if(token.equals("*"))
            {
                int second = nums.pop();
                int first = nums.pop();

                nums.push(first * second);
            }
            else if(token.equals("/"))
            {
                int second = nums.pop();
                int first = nums.pop();

                nums.push(first / second);
            }
            else
            {


                nums.push(Integer.valueOf(token));
            }
        }

        return nums.pop();
    }
}
