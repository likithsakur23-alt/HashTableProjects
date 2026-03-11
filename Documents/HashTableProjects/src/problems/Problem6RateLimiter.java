import java.util.*;

public class Problem6RateLimiter {

    static HashMap<String,Integer> requests = new HashMap<>();

    static boolean allow(String client){

        int count = requests.getOrDefault(client,0);

        if(count<5){
            requests.put(client,count+1);
            return true;
        }

        return false;
    }

    public static void main(String[] args){

        for(int i=0;i<7;i++)
            System.out.println(allow("client1"));
    }
}