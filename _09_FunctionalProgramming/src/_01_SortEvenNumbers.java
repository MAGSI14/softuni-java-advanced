import java.util.*;
import java.util.stream.Stream;

public class _01_SortEvenNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] numbers = scanner.nextLine().split(", ");
        Arrays.stream(numbers)
                .mapToInt(a -> Integer.parseInt(a))
                .forEach(n -> {
                    if(n%2==0){
                        System.out.print(n + ", ");
                    }
                });
        System.out.println();
        Arrays.stream(numbers)
                .sorted()
                .mapToInt(b -> Integer.parseInt(b))
                .forEach(n -> {
                    if(n%2==0){
                        System.out.print(n + ", ");
                    }
                });
    }
}