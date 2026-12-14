class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int n1 = s1.length();
        int n2 = s2.length();

        int right = 0;

        int[] freq1 = new int [26];
        int[] freq2 = new int [26];

        for(char c : s1.toCharArray())
        {
            freq1[c - 'a'] ++;
        }

        int left = 0;
        while(right < n2)
        {
            char c = s2.charAt(right);
            freq2[c - 'a'] ++;

            if(right - left + 1 > n1)
            {
                char delete = s2.charAt(left);
                freq2[delete - 'a']  --;
                left ++;
            }

            if (right - left + 1 == n1) {
                boolean match = true;

                for (int i = 0; i < 26; i++) {
                    if (freq1[i] != freq2[i]) {
                        match = false;
                        break;
                    }
                }

                if (match) {
                    return true;
                }
            }
                        

            right ++;
        }

        return false;
    }

    private boolean feasiable(String s1, String s2,int start)
    {

        StringBuilder sb = new StringBuilder();

        for(int i = start; i < start + s1.length() && i < s2.length(); i ++)
        {
            sb.append(s2.charAt(i));
        }

        char[] chars1 = s1.toCharArray();
        Arrays.sort(chars1);
        String sorted1 = new String(chars1);

        char[] chars2 = sb.toString().toCharArray();
        Arrays.sort(chars2);
        String sorted2 = new String(chars2);
        return sorted1.equals(sorted2);
    }
}
