import java.util.*;
import java.util.function.Predicate;

public class _03_CountUppercaseWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] input = scanner.nextLine().split(" ");
        Predicate<String> uppercase = w -> Character.isUpperCase(w.charAt(0));
        Queue<String> stackOfWords = new ArrayDeque<>();
        Arrays.stream(input)
                .filter(uppercase)
                .forEach(upper -> stackOfWords.offer(upper));
        System.out.println(stackOfWords.size());
        while(!stackOfWords.isEmpty()){
            System.out.println(stackOfWords.poll());
        }
    }
}
