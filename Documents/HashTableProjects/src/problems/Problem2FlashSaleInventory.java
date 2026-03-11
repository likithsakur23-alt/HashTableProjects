import java.util.*;

public class Problem2FlashSaleInventory {

    static HashMap<String,Integer> stock = new HashMap<>();

    public static void purchase(String product){

        if(stock.get(product)>0){
            stock.put(product,stock.get(product)-1);
            System.out.println("Purchase successful");
        } else {
            System.out.println("Out of stock");
        }
    }

    public static void main(String[] args){

        stock.put("IPHONE15",100);

        purchase("IPHONE15");
        purchase("IPHONE15");
    }
}