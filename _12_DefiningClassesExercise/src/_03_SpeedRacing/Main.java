package _03_SpeedRacing;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int countCars = Integer.parseInt(scanner.nextLine());
        Map<String, Car> carMap= new LinkedHashMap<>();
        for (int i = 1; i <= countCars; i++) {
            String [] addCar = scanner.nextLine().split("\\s+");
            String model = addCar[0];
            double fuelAmount = Double.parseDouble(addCar[1]);
            double fuelCostFor1Km = Double.parseDouble(addCar[2]);
            Car car = new Car(model, fuelAmount, fuelCostFor1Km);
            carMap.put(model, car);
        }
        String [] command = scanner.nextLine().split(" ");
        while(!command[0].equals("End")){
            String carModelToDrive = command[1];
            int kmToDrive = Integer.parseInt(command[2]);
            Car carToDrive = carMap.get(carModelToDrive);
            if(!carToDrive.checkIfICanDrive(kmToDrive)){
                System.out.println("Insufficient fuel for the drive");
            }
            command = scanner.nextLine().split(" ");
        }
        for (Car car:carMap.values()) {
            System.out.println(car.toString());
        }
    }
}
