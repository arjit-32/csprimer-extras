import java.util.*;

/**
 * Design Twitter                                        [Medium]
 * Category : Heap / Priority Queue
 * Pattern  : Per-user tweet lists + heap merge of the most recent tweets
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Implement a simplified Twitter with these operations:
 *   postTweet(userId, tweetId)  - user posts a tweet
 *   getNewsFeed(userId)         - the 10 most recent tweet ids from the
 *                                 user and everyone the user follows,
 *                                 newest first
 *   follow(followerId, followeeId) / unfollow(followerId, followeeId)
 * A user cannot unfollow someone they do not follow (do nothing), and
 * a user's own tweets are always in their feed.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : post(1,5); feed(1); follow(1,2); post(2,6); feed(1); unfollow(1,2); feed(1)
 *   Output: feeds: [5], [6, 5], [5]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= userId, followerId, followeeId <= 500
 * 0 <= tweetId <= 10^4
 * All tweet ids are unique
 * At most 3 * 10^4 calls in total
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. You need a global, increasing timestamp to order tweets across users.
 * 2. Store tweets per user; a feed is a merge of up to (follows + 1) sorted lists.
 * 3. Use a max-heap keyed by timestamp (merge k sorted lists) and stop after 10 tweets.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(F log F) per getNewsFeed (F = followees)    Space: O(users + tweets)
 *
 * Run: java DesignTwitter.java
 */
public class DesignTwitter {

    // ================= YOUR SOLUTION =================
    static class Twitter {
        Twitter() {
            // TODO: write your solution here
        }

        void postTweet(int userId, int tweetId) {
            // TODO: write your solution here
        }

        List<Integer> getNewsFeed(int userId) {
            // TODO: write your solution here
            return new ArrayList<>();
        }

        void follow(int followerId, int followeeId) {
            // TODO: write your solution here
        }

        void unfollow(int followerId, int followeeId) {
            // TODO: write your solution here
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        Twitter tw = new Twitter();
        tw.postTweet(1, 5);
        check("getNewsFeed(1)", tw.getNewsFeed(1), List.of(5));
        tw.follow(1, 2);
        tw.postTweet(2, 6);
        check("getNewsFeed(1)", tw.getNewsFeed(1), List.of(6, 5));
        tw.unfollow(1, 2);
        check("getNewsFeed(1)", tw.getNewsFeed(1), List.of(5));
        check("getNewsFeed(2)", tw.getNewsFeed(2), List.of(6));
        check("getNewsFeed(2)", tw.getNewsFeed(2), List.of(6));
        tw.postTweet(3, 100);
        tw.postTweet(3, 101);
        tw.postTweet(3, 102);
        tw.postTweet(3, 103);
        tw.postTweet(3, 104);
        tw.postTweet(3, 105);
        tw.postTweet(3, 106);
        tw.postTweet(3, 107);
        tw.postTweet(3, 108);
        tw.postTweet(3, 109);
        tw.postTweet(3, 110);
        tw.postTweet(3, 111);
        check("getNewsFeed(3)", tw.getNewsFeed(3), List.of(111, 110, 109, 108, 107, 106, 105, 104, 103, 102));
        tw.follow(1, 3);
        tw.postTweet(1, 7);
        check("getNewsFeed(1)", tw.getNewsFeed(1), List.of(7, 111, 110, 109, 108, 107, 106, 105, 104, 103));
        check("getNewsFeed(9)", tw.getNewsFeed(9), List.of());
        summary();
    }

    // ---- tiny test helper (no libraries needed) ----
    static int passed = 0, failed = 0;

    static void check(String name, Object actual, Object expected) {
        boolean ok = Objects.deepEquals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name
                + (ok ? "" : "  expected=" + show(expected) + "  actual=" + show(actual)));
    }

    static String show(Object o) {
        return o instanceof Object[] ? Arrays.deepToString((Object[]) o)
                : o instanceof int[] ? Arrays.toString((int[]) o)
                : o instanceof long[] ? Arrays.toString((long[]) o)
                : o instanceof char[] ? Arrays.toString((char[]) o)
                : o instanceof boolean[] ? Arrays.toString((boolean[]) o)
                : String.valueOf(o);
    }

    static void summary() {
        System.out.println("\n" + passed + " passed, " + failed + " failed");
    }
}
