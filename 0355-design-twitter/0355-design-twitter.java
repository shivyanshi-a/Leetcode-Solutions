class Twitter {

    private int time;
    private Map<Integer, List<int[]>> tweets;
    private Map<Integer, Set<Integer>> followings;

    public Twitter() {
        time = 0;
        tweets = new HashMap<>();
        followings = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId, new ArrayList<>());
        tweets.get(userId).add(new int[]{time++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[0] - a[0]
        );

        Set<Integer> users = new HashSet<>();
        users.add(userId);
        users.addAll(followings.getOrDefault(userId, new HashSet<>()));

        for (int user : users) {
            List<int[]> list = tweets.getOrDefault(user, new ArrayList<>());

            for (int[] tweet : list) {
                pq.offer(tweet);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!pq.isEmpty() && result.size() < 10) {
            result.add(pq.poll()[1]);
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;

        followings.putIfAbsent(followerId, new HashSet<>());
        followings.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followings.containsKey(followerId)) {
            followings.get(followerId).remove(followeeId);
        }
    }
}