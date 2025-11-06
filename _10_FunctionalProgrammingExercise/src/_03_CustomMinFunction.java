import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public class _03_CustomMinFunction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Function <String, Integer> parse = n -> Integer.parseInt(n);
        Consumer<List<Integer>> print = n -> System.out.println(Collections.min(n));
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer :: parseInt)
                .collect(Collectors.toList());
        print.accept(numbers);
    }
}
