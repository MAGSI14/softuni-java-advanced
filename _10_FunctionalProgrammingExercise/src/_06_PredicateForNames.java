import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class _06_PredicateForNames {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int length = Integer.parseInt(scanner.nextLine());
        Predicate<String> compare = n -> n.length()<=length;
        Consumer<String> print = n -> System.out.println(n);
        String [] names = scanner.nextLine().split(" ");
        Arrays.stream(names)
                .filter(n -> compare.test(n))
                .forEach(n -> print.accept(n));

    }
}
