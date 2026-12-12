class Solution {

    public String encode(List<String> strs) {
        
        StringBuilder sb = new StringBuilder();

        for(String s : strs)
        {

            sb.append(s.length()).append("#").append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {

        int i = 0;
        int n = str.length();

        List<String> res = new ArrayList<>();

        while(i < n)
        {
            int num = 0;
            while(i < n && str.charAt(i) != '#')
            {
                num = num * 10 + (str.charAt(i) - '0');
                i ++;
            }

            //skip character #
            i ++;

            res.add(str.substring(i,i + num));

            i += num;
        }

        return res;
    }
}
