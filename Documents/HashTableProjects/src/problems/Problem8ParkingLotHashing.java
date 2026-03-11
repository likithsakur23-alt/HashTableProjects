import java.util.*;

public class Problem8ParkingLotHashing {

    static String[] parking = new String[10];

    static void park(String plate){

        int index = Math.abs(plate.hashCode()%10);

        while(parking[index]!=null)
            index = (index+1)%10;

        parking[index]=plate;

        System.out.println("Parked at spot "+index);
    }

    public static void main(String[] args){

        park("ABC123");
        park("XYZ999");
    }
}