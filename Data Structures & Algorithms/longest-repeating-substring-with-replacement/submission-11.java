
class Solution {
    public int characterReplacement(String s, int k) {
        int max = 0;
        int left = 0;
        int right = 0;
        int n = s.length();

        // invariant: window.length - maxFreq <= k
        Map<Character, Integer> map = new HashMap<>();
        int maxFreq = 0;

        while (right < n) {
            // 1. Expand window: add right character
            char c = s.charAt(right);
            map.put(c,map.getOrDefault(c,0) + 1);

            // 2. Update maxFreq
            maxFreq = Math.max(maxFreq,map.get(c));

            // 3. Shrink window until valid
            while(right - left + 1 - maxFreq > k)
            {   
                map.put(s.charAt(left),map.get(s.charAt(left)) - 1);

                for(int v : map.values())
                {
                    maxFreq = Math.max(maxFreq, v);
                }

                left ++;
            }

            // 4. Update answer
            max = Math.max(right - left + 1, max);
            // 5. Move right
            right ++;
        }

        return max;
    }
}
