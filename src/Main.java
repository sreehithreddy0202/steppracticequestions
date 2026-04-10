import java.util.*;

// Week 3: Client Risk Score Ranking
public class Main {
    static class Client {
        String name; int riskScore;
        Client(String name, int score) { this.name = name; this.riskScore = score; }
        @Override
        public String toString() { return name + "(" + riskScore + ")"; }
    }

    public static void insertionSortDesc(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].riskScore < key.riskScore) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Client[] clients = { new Client("C", 80), new Client("A", 20), new Client("B", 50) };
        insertionSortDesc(clients);
        System.out.println("Top Risks (Desc): " + Arrays.toString(clients));
    }
}