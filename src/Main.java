import java.util.*;

public class Main {
    static class DNSEntry {
        String ip; long expiry;
        DNSEntry(String ip, int ttl) {
            this.ip = ip;
            this.expiry = System.currentTimeMillis() + (ttl * 1000);
        }
    }
    static HashMap<String, DNSEntry> dnsCache = new HashMap<>();

    public static void resolve(String domain) {
        DNSEntry entry = dnsCache.get(domain);
        if (entry != null && System.currentTimeMillis() < entry.expiry) {
            System.out.println("Cache HIT: " + entry.ip);
        } else {
            System.out.println("Cache MISS. Querying Upstream...");
            dnsCache.put(domain, new DNSEntry("8.8.8.8", 5));
        }
    }

    public static void main(String[] args) {
        resolve("google.com");
        resolve("google.com");
    }
}