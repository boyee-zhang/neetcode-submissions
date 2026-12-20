class Solution {
    public static record node(int position, int speed){};

    public int carFleet(int target, int[] position, int[] speed) {
        
        List<node> nodes = new ArrayList<>();
        for(int i = 0; i < position.length; i ++)
        {
            nodes.add(new node(position[i],speed[i]));
        }

        if (position.length == 0) {
            return 0;
        }

        nodes.sort((a,b) -> Integer.compare(b.position,a.position));


        int count = 0;

        double lastFleetArriveTime = -1.0;

        for(int i = 0; i < nodes.size(); i ++)
        {
            if(lastFleetArriveTime == -1.0 || lastFleetArriveTime < (double)(target - nodes.get(i).position) / nodes.get(i).speed)
            {
                count ++;
                lastFleetArriveTime = (double)(target - nodes.get(i).position) / nodes.get(i).speed;
                System.out.println(lastFleetArriveTime);
            }
        }

        return count;
    }
}
