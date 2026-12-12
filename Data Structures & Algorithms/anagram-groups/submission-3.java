class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();

        HashMap<String,List<String>> map = new HashMap<>();

        for(String s : strs)
        {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);

            map.putIfAbsent(String.valueOf(chars), new ArrayList());

            map.get(String.valueOf(chars)).add(s);
        }


        // System.out.println(map);

        map.forEach((k,v) -> {
            res.add(v);
        });

        return res;
    }
}
