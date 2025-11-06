import java.util.*;
import java.util.stream.Collectors;
public class _05_ReverseAndExclude {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer :: parseInt)
                .collect(Collectors.toList());
        Collections.reverse(numbers);
        int divide = Integer.parseInt(scanner.nextLine());
        for (int i =0; i<numbers.size(); i++) {
            if(numbers.get(i)%divide==0){
                numbers.remove(numbers.get(i));
            }
        }
        for (int num:numbers) {
            System.out.println(num);
        }
    }
}
