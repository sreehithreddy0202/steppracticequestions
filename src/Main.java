import java.util.*;

public class Main {
    static HashMap<String, Integer> pageViews = new HashMap<>();
    static HashMap<String, HashSet<String>> uniqueUsers = new HashMap<>();

    public static void processEvent(String url, String userId) {
        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);
        uniqueUsers.computeIfAbsent(url, k -> new HashSet<>()).add(userId);
        System.out.println(url + " | Views: " + pageViews.get(url) + " | Uniques: " + uniqueUsers.get(url).size());
    }

    public static void main(String[] args) {
        processEvent("/home", "user1");
        processEvent("/home", "user2");
    }
}