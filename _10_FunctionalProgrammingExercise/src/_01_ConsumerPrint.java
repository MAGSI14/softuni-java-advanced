import java.util.*;
import java.util.function.Consumer;

public class _01_ConsumerPrint {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Consumer<String> print = c -> System.out.println(c);
        String [] input = scanner.nextLine().split(" ");
        Arrays.stream(input)
                .forEach(c -> print.accept(c));
    }
}