import java.util.*;

public class Main {
    static HashMap<String, Integer> inventory = new HashMap<>();
    static LinkedHashMap<Integer, String> waitingList = new LinkedHashMap<>();

    public static synchronized void purchaseItem(String productId, int userId) {
        int stock = inventory.getOrDefault(productId, 0);
        if (stock > 0) {
            inventory.put(productId, stock - 1);
            System.out.println("User " + userId + " purchased " + productId + ". Stock: " + (stock - 1));
        } else {
            waitingList.put(userId, productId);
            System.out.println("User " + userId + " added to waiting list for " + productId);
        }
    }

    public static void main(String[] args) {
        inventory.put("IPHONE15", 2);
        purchaseItem("IPHONE15", 101);
        purchaseItem("IPHONE15", 102);
        purchaseItem("IPHONE15", 103); // Should go to waiting list
    }
}