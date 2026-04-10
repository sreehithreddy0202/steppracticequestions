import java.util.*;

public class Main {
    public static void detectFraud(int[] txns, int target) {
        HashSet<Integer> seen = new HashSet<>();
        for (int val : txns) {
            if (seen.contains(target - val)) {
                System.out.println("FRAUD MATCH: " + val + " & " + (target - val));
            }
            seen.add(val);
        }
    }

    public static void main(String[] args) {
        detectFraud(new int[]{100, 400, 300}, 500);
    }
}