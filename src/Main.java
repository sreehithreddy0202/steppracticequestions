import java.util.*;

// Week 4: Risk Threshold Binary Lookup (Floor and Ceiling)
public class Main {
    public static void findFloorCeiling(int[] arr, int target) {
        int floor = -1, ceiling = -1;
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                floor = ceiling = arr[mid];
                break;
            } else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                ceiling = arr[mid];
                high = mid - 1;
            }
        }
        System.out.println("Target: " + target + " -> Floor: " + floor + ", Ceiling: " + ceiling);
    }

    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};
        findFloorCeiling(risks, 30);
    }
}