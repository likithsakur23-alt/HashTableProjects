import java.util.*;

public class Problem4PlagiarismDetector {

    static HashMap<String,Integer> map = new HashMap<>();

    static int checkSimilarity(String text){

        String[] words = text.split(" ");

        int count = 0;

        for(String w : words){

            map.put(w,map.getOrDefault(w,0)+1);

            if(map.get(w)>1)
                count++;
        }

        return count;
    }

    public static void main(String[] args){

        String doc = "this is a simple simple plagiarism test";

        System.out.println("Similarity Score: "+checkSimilarity(doc));
    }
}