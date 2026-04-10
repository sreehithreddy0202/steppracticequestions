import java.util.*;

// Week 3: Transaction Fee Sorting
public class Main {
    static class Transaction {
        String id; double fee; String ts;
        Transaction(String id, double fee, String ts) { this.id = id; this.fee = fee; this.ts = ts; }
        public String toString() { return id + ":" + fee + "@" + ts; }
    }

    public static void bubbleSort(List<Transaction> txns) {
        int n = txns.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (txns.get(j).fee > txns.get(j + 1).fee) {
                    Collections.swap(txns, j, j + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        List<Transaction> txns = new ArrayList<>();
        txns.add(new Transaction("id1", 10.5, "10:00"));
        txns.add(new Transaction("id2", 25.0, "09:30"));
        txns.add(new Transaction("id3", 5.0, "10:15"));

        bubbleSort(txns);
        System.out.println("Sorted: " + txns);
        txns.stream().filter(t -> t.fee > 50).forEach(t -> System.out.println("Outlier: " + t));
    }
}