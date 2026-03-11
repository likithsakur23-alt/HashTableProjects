import java.util.*;

public class Problem7AutocompleteSystem {

    static HashMap<String,Integer> queries = new HashMap<>();

    static void addQuery(String q){
        queries.put(q,queries.getOrDefault(q,0)+1);
    }

    static void search(String prefix){

        for(String q:queries.keySet())
            if(q.startsWith(prefix))
                System.out.println(q);
    }

    public static void main(String[] args){

        addQuery("java tutorial");
        addQuery("javascript guide");

        search("jav");
    }
}