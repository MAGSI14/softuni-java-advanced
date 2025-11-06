import org.w3c.dom.ranges.Range;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class _06_FindEvensOrOdds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Function<String, Integer> parse = n -> Integer.parseInt(n);
        int [] bounds = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(n -> parse.apply(n))
                .toArray();
        int lowerBound = bounds[0];
        int upperBound = bounds[1];
        String oddOrEven = scanner.nextLine();
        Predicate<Integer> filterCondition = oddOrEven.equals("odd") ? (x -> x%2!=0) : (x -> x%2==0);
        IntStream.rangeClosed(lowerBound , upperBound)
                .filter(num -> filterCondition.test(num))
                .forEach(num -> System.out.print(num + " "));
    }
}
