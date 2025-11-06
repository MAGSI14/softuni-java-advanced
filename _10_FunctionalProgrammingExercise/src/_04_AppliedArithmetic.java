import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class _04_AppliedArithmetic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Function<List<Integer>, List<Integer>> add = n -> n.stream().map(k -> k+1).collect(Collectors.toList());
        Function<List<Integer>, List<Integer>> subtract = n -> n.stream().map(k -> k-1).collect(Collectors.toList());
        Function<List<Integer>, List<Integer>> multiply = n -> n.stream().map(k -> k*2).collect(Collectors.toList());
        Function<String, Integer> parse = n -> Integer.parseInt(n);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(n -> parse.apply(n))
                .toList();
        List<Integer> finalNumbers = numbers;
        Consumer<List<Integer>> print = n ->
            n.forEach (number -> System.out.print(number + " "));
        String command = scanner.nextLine();
        while(!command.equals("end")){
            if(command.equals("add")){
                numbers = add.apply(numbers);
            } else if(command.equals("subtract")){
                numbers = subtract.apply(numbers);
            } else if(command.equals("multiply")){
                numbers = multiply.apply(numbers);
            } else if(command.equals("print")){
                print.accept(numbers);
            }
            command = scanner.nextLine();
        }
    }
}
