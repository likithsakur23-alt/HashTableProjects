import java.util.*;

public class Problem3DNSCache {

    static HashMap<String,String> cache = new HashMap<>();

    static String resolve(String domain){

        if(cache.containsKey(domain))
            return "Cache HIT: "+cache.get(domain);

        String ip="192.168."+new Random().nextInt(255);

        cache.put(domain,ip);

        return "Cache MISS: "+ip;
    }

    public static void main(String[] args){

        System.out.println(resolve("google.com"));
        System.out.println(resolve("google.com"));
    }
}