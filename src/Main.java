import java.util.*;

public class Main {
    static String[] spots = new String[10];

    public static void park(String plate) {
        int hash = Math.abs(plate.hashCode() % 10);
        while (spots[hash] != null) {
            hash = (hash + 1) % 10;
        }
        spots[hash] = plate;
        System.out.println("Car " + plate + " parked at spot " + hash);
    }

    public static void main(String[] args) {
        park("ABC-123");
        park("XYZ-789");
    }
}