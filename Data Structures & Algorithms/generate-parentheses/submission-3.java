class Solution {
    List<String> res = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        dfs(n,n,new StringBuilder());

        return res;
    }

    public void dfs(int left, int right,StringBuilder sb)
    {
        if(right < left || left < 0 || right < 0)
        {
            return;
        }

        if(left == 0 && right == 0)
        {
            res.add(sb.toString());
        }

        //choose left 
        sb.append("(");
        dfs(left - 1, right,sb);
        sb.deleteCharAt(sb.length() - 1);

        //choose right

        sb.append(")");
        dfs(left,right - 1, sb);
        sb.deleteCharAt(sb.length() - 1);
    }
}
