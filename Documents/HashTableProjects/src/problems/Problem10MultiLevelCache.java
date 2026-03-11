import java.util.*;

public class Problem10MultiLevelCache {

    static HashMap<String,String> L1 = new HashMap<>();
    static HashMap<String,String> L2 = new HashMap<>();

    static String getVideo(String id){

        if(L1.containsKey(id))
            return "L1 Cache HIT";

        if(L2.containsKey(id)){
            L1.put(id,L2.get(id));
            return "L2 Cache HIT";
        }

        L2.put(id,"video_data");

        return "Database HIT";
    }

    public static void main(String[] args){

        System.out.println(getVideo("video1"));
        System.out.println(getVideo("video1"));
    }
}