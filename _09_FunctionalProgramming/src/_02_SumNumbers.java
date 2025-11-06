import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class _02_SumNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Function<String, Integer> parse = n-> Integer.parseInt(n);
        List <Integer> numbers = Arrays.stream(scanner.nextLine().split(", "))
                .map(elem -> parse.apply(elem))
                .collect(Collectors.toList());
        System.out.println("Count = " + numbers.size());
        int sum = numbers.stream()
                .mapToInt(n -> n)
                .sum();
        System.out.println("Sum = " + sum);
    }
}
