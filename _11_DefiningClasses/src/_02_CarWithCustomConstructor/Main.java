package _02_CarWithCustomConstructor;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++) {
            String[] carParts = scanner.nextLine().split(" ");
            if (carParts.length > 1) {
                Car car = new Car(carParts[0], carParts[1], Integer.parseInt(carParts[2]));
                System.out.println(car.carInfo());
            } else {
                Car car = new Car(carParts[0]);
                System.out.println(car.carInfo());
            }

        }
    }
}
