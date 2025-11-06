package _01_Car;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Car car = new Car();
        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++) {
            String [] input = scanner.nextLine().split(" ");
            car.setBrand(input[0]);
            car.setModel(input[1]);
            car.setHp(Integer.parseInt(input[2]));
            System.out.println(car.carInfo());
        }

    }
}
