class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int n1 = s1.length();
        int n2 = s2.length();


        for(int i = 0; i < n2; i++)
        {
            if(feasiable(s1,s2,i))
            {
                return true;
            }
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
