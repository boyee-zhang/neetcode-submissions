class Solution {
    List<String> res = new ArrayList<>();
    Map<Character,String> map = new HashMap<>();
    public List<String> letterCombinations(String digits) {

        if(digits == null || digits.isEmpty())
        {
            return res;
        }
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        
        dfs(digits,0,new StringBuilder());

        return res;
    }

    public void dfs(String s, int index,StringBuilder sb)
    {
        if(index == s.length())
        {
            res.add(sb.toString());
            return;
        }

        for(char c : map.get(s.charAt(index)).toCharArray())
        {
            sb.append(c);
            dfs(s,index + 1,sb);
            sb.deleteCharAt(sb.length() - 1);
        }

    }
}
