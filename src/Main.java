import java.util.*;

public class Main {
    static HashMap<String, Integer> counts = new HashMap<>();

    public static void checkRate(String ip) {
        int current = counts.getOrDefault(ip, 0);
        if (current >= 3) {
            System.out.println("429 Too Many Requests for " + ip);
        } else {
            counts.put(ip, current + 1);
            System.out.println("Request Allowed. Count: " + (current + 1));
        }
    }

    public static void main(String[] args) {
        for(int i=0; i<4; i++) checkRate("192.168.1.1");
    }
}