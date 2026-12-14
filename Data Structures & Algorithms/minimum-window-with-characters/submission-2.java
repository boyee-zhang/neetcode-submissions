class Solution {
    public String minWindow(String s, String t) {
        int left = 0;
        int right = 0;
        
        int[] freq1 = new int [128];
        int[] freq2 = new int [128];
        int n1 = s.length();
        int min = 1000000;
        String res = "";

        if(s.length() < t.length())
        {
            return res;
        }

        for(char c : t.toCharArray())
        {
            freq2[c] ++;
        }


        while(right < n1)
        {
            char c = s.charAt(right);
            freq1[c]++;

            while(samePer(freq1,freq2))
            {
                if(min > right - left + 1)
                {
                    min = right - left + 1;
                    res = s.substring(left,right + 1);
                }

                freq1[s.charAt(left)] --;
                left ++;
            }

            right ++;
        }

        return res;
    }

    private boolean samePer(int[] freq1, int[] freq2) {
        for (int i = 0; i < 128; i++) {
            if (freq1[i] < freq2[i]) {
                return false;
            }
        }

        return true;
    }
}
