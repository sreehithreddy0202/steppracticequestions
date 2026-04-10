import java.util.*;

public class Main {
    public static void analyze(String doc1, String doc2) {
        Set<String> set1 = new HashSet<>(Arrays.asList(doc1.toLowerCase().split(" ")));
        Set<String> set2 = new HashSet<>(Arrays.asList(doc2.toLowerCase().split(" ")));

        long matches = set1.stream().filter(set2::contains).count();
        double similarity = (double) matches / set1.size() * 100;

        System.out.println("Similarity Score: " + similarity + "%");
    }

    public static void main(String[] args) {
        analyze("Java is a programming language", "Java is a language for coding");
    }
}