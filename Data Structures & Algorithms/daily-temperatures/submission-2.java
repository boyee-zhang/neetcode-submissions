class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int [n];

        Deque<Integer> st = new ArrayDeque<>();

        for(int i = 0; i < n; i ++)
        {
            while(!st.isEmpty() && temperatures[st.peek()] < temperatures[i])
            {
                res[st.peek()] = i - st.pop();
            }
            
            if(st.isEmpty() || temperatures[st.peek()] >= temperatures[i])
            {
                st.push(i);
            }
        }


        return res;
    }
}
