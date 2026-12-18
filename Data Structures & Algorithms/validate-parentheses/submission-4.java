class Solution {
    public boolean isValid(String s) {
        s.trim();
        
        Deque<Character> stack = new ArrayDeque<>();

        for(char c : s.toCharArray())
        {

            if(c == '(' || c == '{' || c == '[')
            stack.push(c);
            else
            {   

                if(stack.isEmpty())
                {
                    return false;
                }
                
                if(c == ')' && stack.pop() != '(')
                {
                    return false;
                }
                if(c == ']' && stack.pop() != '[')
                {
                    return false;
                }
                if(c == '}' && stack.pop() != '{')
                {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
