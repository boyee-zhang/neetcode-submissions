class TimeMap {

    public static record node(String v, int time){};
    HashMap<String,List<node>> map;
    public TimeMap() {
        map = new HashMap<>();    
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new node(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        
        if(!map.containsKey(key))
        {
            return "";
        }

        List<node> values = map.get(key);

        int left = 0;
        int right = values.size() - 1;
        
        int res = -1;

        while(left <= right)
        {
            int mid = left + (right - left) / 2;

            if(values.get(mid).time > timestamp)
            {
                right = mid - 1;
            }
            else
            {
                res = mid;
                left = mid + 1;
            }
        }

        return res == -1 ? "" : values.get(res).v;
    }
}
