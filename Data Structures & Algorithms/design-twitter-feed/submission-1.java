public record Pair(int count, int tweetId){};
public record TweetIndex(int count, int tweetId, int index, int userId){};

class Twitter {
    Map<Integer, Set<Integer>> followMap = new HashMap<>();
    Map<Integer, List<Pair>> tweetMap = new HashMap<>();
    int count = 0;

    public Twitter() {
    }
    
    public void postTweet(int userId, int tweetId) {
        List<Pair> tweets = tweetMap.getOrDefault(userId, new ArrayList<Pair>());
        tweets.addFirst(new Pair(count, tweetId));
        tweetMap.put(userId, tweets);
        count++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<TweetIndex> minHeap = new PriorityQueue<>(Comparator.comparingInt(TweetIndex::count));

        Set<Integer> followers = new HashSet<>(followMap.getOrDefault(userId, new HashSet<>()));
        followers.add(userId);
        int totalTweets = 0;

        // initial filter to which 10 users have the oldest tweets
        for (int follower : followers) {
            List<Pair> tweets = tweetMap.getOrDefault(follower, new ArrayList<>());
            totalTweets += tweets.size();
            if (tweets.size() != 0) {
                Pair mostRecentTweet = tweets.get(0);
                TweetIndex tmp = new TweetIndex(mostRecentTweet.count(), 
                                    mostRecentTweet.tweetId(),
                                    0,
                                    follower);
                
                minHeap.add(tmp);

                if (minHeap.size() > 10) {
                    minHeap.poll();
                }
            }
        }

        PriorityQueue<TweetIndex> maxHeap = new PriorityQueue<>(Comparator.comparingInt(TweetIndex::count).reversed());
        maxHeap.addAll(minHeap);

        List<Integer> feed = new ArrayList<>();
        while (!maxHeap.isEmpty() && feed.size() < 10) {
            TweetIndex mostRecent = maxHeap.poll();
            int tweetIndex = mostRecent.index();
            int tweeterId = mostRecent.userId();
            if (tweetIndex + 1 < tweetMap.get(tweeterId).size()) {
                Pair prevTweet = tweetMap.get(tweeterId).get(tweetIndex + 1);
                TweetIndex tmp = new TweetIndex(prevTweet.count(), prevTweet.tweetId(), tweetIndex + 1, tweeterId);
                maxHeap.add(tmp);

            }

            feed.add(mostRecent.tweetId());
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
