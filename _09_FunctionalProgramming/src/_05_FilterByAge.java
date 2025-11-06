import java.util.*;
import java.util.function.*;
import java.util.stream.Stream;

public class _05_FilterByAge {
private static Predicate<Integer> getPredicate(String condition, int ageLimit) {
    if(condition.equals("older")){
        return x -> x >= ageLimit;
    }else if(condition.equals("younger")){
        return x -> x <= ageLimit;
    }
    throw new RuntimeException("Bad condition! Use 'older' or 'younger'");
    }
    private static Consumer<Map.Entry<String, Integer>> getPrintConsumer(String format){
    if(format.equals("name")){
        return e -> System.out.println(e.getKey());
    } else if(format.equals("age")){
        return e -> System.out.println(e.getValue());
    }else {
        return e -> System.out.println(e.getKey() + " - " + e.getValue());
    }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Map <String, Integer> people = new LinkedHashMap<>();
        while(n>0){
            String[] input = scanner.nextLine().split(", ");
            people.put(input[0], Integer.parseInt(input[1]));
            n--;
        }
        String condition = scanner.nextLine();
        int ageLimit = Integer.parseInt(scanner.nextLine());
        String format = scanner.nextLine();
        Predicate <Integer> filter = getPredicate(condition, ageLimit);
        Consumer <Map.Entry<String, Integer>> print = getPrintConsumer(format);
        people.entrySet().stream()
                .filter(entry -> filter.test(entry.getValue()))
                .forEach(entry -> print.accept(entry));
    }
}
