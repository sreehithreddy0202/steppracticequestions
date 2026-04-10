import java.util.*;

public class Main {
    static HashMap<String, Integer> history = new HashMap<>();

    public static void addSearch(String query) {
        history.put(query, history.getOrDefault(query, 0) + 1);
        System.out.println("Query: " + query + " | Count: " + history.get(query));
    }

    public static void main(String[] args) {
        addSearch("java");
        addSearch("java");
    }
}