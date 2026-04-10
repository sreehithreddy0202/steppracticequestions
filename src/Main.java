import java.util.*;

public class Main {
    static LinkedHashMap<String, String> l1Cache = new LinkedHashMap<>(3, 0.75f, true);

    public static void fetch(String videoId) {
        if (l1Cache.containsKey(videoId)) {
            System.out.println("L1 HIT: " + videoId);
        } else {
            l1Cache.put(videoId, "Data");
            System.out.println("L1 MISS. Added " + videoId);
        }
    }

    public static void main(String[] args) {
        fetch("V1");
        fetch("V1");
    }
}