public record Pair(int count, int tweetId){};

class Twitter {
    Map<Integer, Set<Integer>> followMap = new HashMap<>();
    Map<Integer, List<Pair>> tweetMap = new HashMap<>();
    int count = 0;

    public Twitter() {
    }
    
    public void postTweet(int userId, int tweetId) {
        List<Pair> tweets = tweetMap.getOrDefault(userId, new ArrayList<Pair>());
        tweets.add(new Pair(count, tweetId));
        tweetMap.put(userId, tweets);
        count++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Pair> tweets = new ArrayList<>(tweetMap.getOrDefault(userId, new ArrayList<>()));
        Set<Integer> followers = followMap.getOrDefault(userId, new HashSet<>());

        for (int follower : followers) {
            tweets.addAll(tweetMap.getOrDefault(follower, new ArrayList<>()));
        }

        tweets.sort(Comparator.comparingInt(Pair::count).reversed());
        
        List<Integer> feed = new ArrayList<>();
        int limit = Math.min(10, tweets.size());
        for (int i = 0; i < limit; i++) {
            feed.add(tweets.get(i).tweetId());
        }
        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        Set<Integer> followers = followMap.getOrDefault(followerId, new HashSet<Integer>());
        followers.add(followeeId);
        followMap.put(followerId, followers);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followers = followMap.getOrDefault(followerId, new HashSet<Integer>());
        followers.remove(followeeId);
        followMap.put(followerId, followers);        
    }
}
