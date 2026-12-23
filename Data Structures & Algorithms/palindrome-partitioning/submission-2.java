class Solution {
    List<List<String>> res = new ArrayList<>();
    public List<List<String>> partition(String s) {
        dfs(s,0,new ArrayList<>());

        return res;
    }

    public void dfs(String s, int index,List<String> path)
    {
        if(index == s.length())
        {
            res.add(new ArrayList<>(path));
            return;
        }

        for(int i = index; i < s.length(); i ++)
        {
            
            if(feasiable(s,index,i))
            {
                path.add(s.substring(index,i + 1));
                dfs(s,i + 1,path);
                path.removeLast();
            }
        
        }

    }

    private boolean feasiable(String s,int left, int right)
    {
        while(left <= right)
        {
            if(s.charAt(left) != s.charAt(right))
            {
                return false;
            }

            left ++;
            right --;
        }

        return true;
    }
}
