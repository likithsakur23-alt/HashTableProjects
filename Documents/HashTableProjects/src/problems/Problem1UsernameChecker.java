import java.util.*;

public class Problem1UsernameChecker {

    static HashMap<String,Integer> users = new HashMap<>();
    static HashMap<String,Integer> attempts = new HashMap<>();

    public static boolean checkAvailability(String username){

        attempts.put(username,attempts.getOrDefault(username,0)+1);

        return !users.containsKey(username);
    }

    public static void main(String[] args){

        users.put("john_doe",1);
        users.put("admin",2);

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter username: ");
        String name=sc.nextLine();

        if(checkAvailability(name))
            System.out.println("Available");
        else
            System.out.println("Taken");
    }
}