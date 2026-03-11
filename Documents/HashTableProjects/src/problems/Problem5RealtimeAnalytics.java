import java.util.*;

public class Problem5RealtimeAnalytics {

    static HashMap<String,Integer> pageViews = new HashMap<>();

    static void visit(String page){

        pageViews.put(page,pageViews.getOrDefault(page,0)+1);
    }

    public static void main(String[] args){

        visit("/home");
        visit("/news");
        visit("/home");

        System.out.println(pageViews);
    }
}