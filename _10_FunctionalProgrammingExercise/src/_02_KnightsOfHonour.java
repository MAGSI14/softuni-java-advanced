import java.util.*;
import java.util.function.Consumer;

public class _02_KnightsOfHonour {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] input = scanner.nextLine().split(" ");
        Consumer<String> print = c -> System.out.println("Sir " + c);
        Arrays.stream(input)
                .forEach(c -> print.accept(c));
    }
}
