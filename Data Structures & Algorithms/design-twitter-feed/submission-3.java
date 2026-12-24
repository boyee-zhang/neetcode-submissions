class Twitter {

    public static record Tweet(int id, int stamp){};

    HashMap<Integer,List<Tweet>> users;
    HashMap<Integer,Set<Integer>> follower;
    int count;

    public Twitter() {
        count = 0;
        users = new HashMap<>();
        follower = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        users.putIfAbsent(userId,new ArrayList<>());

        users.get(userId).add(new Tweet(tweetId,count ++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();

        PriorityQueue<Tweet> pq = new PriorityQueue<>((a,b) -> a.stamp - b.stamp);
        List<Tweet> list = new ArrayList<>();

        if(follower.containsKey(userId))
        {
            for(int followee : follower.get(userId))
            {
                list.addAll(users.get(followee));
            }
        }

        if(users.containsKey(userId))
        list.addAll(users.get(userId));

        for(Tweet t : list)
        {
            pq.add(t);

            if(pq.size() > 10)
            {
                pq.poll();
            }
        }

       while (!pq.isEmpty()) {
            res.add(pq.poll().id);
        }

        Collections.reverse(res);

        // Collections.sort(res);
        // Collections.reverse(res);

        return res;
    }
    
    public void follow(int followerId, int followeeId) {    
        follower.putIfAbsent(followerId,new HashSet<>());
        follower.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(follower.containsKey(followerId))
        {
            follower.get(followerId).remove(followeeId);
        }
    }
}
