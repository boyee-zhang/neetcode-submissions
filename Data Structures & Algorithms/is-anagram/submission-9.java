class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n != m)
        {
            return false;
        }

        int[] schars = new int [26];
        int[] tchars = new int [26];

        for(char c : s.toCharArray())
        {
            int index = c - 'a';

            schars[index] ++;
        }

        for(char c : t.toCharArray())
        {
            int index = c - 'a';

            tchars[index] ++;
        }


        for(int i = 0; i < 26; i ++)
        {
            if(schars[i] != tchars[i])
            {
                return false;
            }
        }

        return true;
    }
}
