import java.util.*;
public class _01_ParkingLot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        Set<String> cars = new LinkedHashSet<>();
        while(!input.equals("END")){
            String [] dirNNum = input.split(", ");
            if(dirNNum[0].equals("IN")){
                cars.add(dirNNum[1]);
            }else{
                cars.remove(dirNNum[1]);
            }
            input = scanner.nextLine();
        }
        if(cars.isEmpty()){
            System.out.println("Parking Lot is Empty");
        }else{
            for (String car: cars) {
                System.out.println(car);
            }
        }
    }
}