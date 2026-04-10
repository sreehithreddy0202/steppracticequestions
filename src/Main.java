import java.util.*;

// Week 4: Account ID Lookup in Transaction Logs (Binary Search)
public class Main {
    public static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int res = target.compareTo(arr[mid]);
            if (res == 0) return mid;
            if (res > 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] logs = {"accA", "accB", "accB", "accC"};
        Arrays.sort(logs); // Binary search requires sorted input
        int index = binarySearch(logs, "accB");
        System.out.println("First occurrence of accB found at index: " + index);
    }
}