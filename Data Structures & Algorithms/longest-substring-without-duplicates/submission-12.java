class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        int left = 0;
        int right = 0;
        int n = s.length();
        int max = 0;

        while(right < n)
        {
            if(!map.containsKey(s.charAt(right)))
            {
                map.put(s.charAt(right), right);

                max = Math.max(max ,right - left + 1);
            }
            else
            {
                int index = map.get(s.charAt(right));
                char c = s.charAt(right);

                for(int i = left; i <= index; i ++)
                {
                    map.remove(s.charAt(i));
                }
                left = index + 1;
                map.put(c,right);

                // System.out.println(map);
            }
            right ++;
        }

        return max;
    }
}
