import java.util.*;
public class _04_CountRealNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map <Double, Integer> occurrence = new LinkedHashMap<>();
        String [] numbers = scanner.nextLine().split(" ");
        for (int i = 0; i < numbers.length; i++) {
            double number = Double.parseDouble(numbers[i]);
            if(!occurrence.containsKey(number)){
                occurrence.put(number, 1);
            } else {
                occurrence.put(number,occurrence.get(number)+1 );
            }
        }
        for (Double occur : occurrence.keySet()) {
            System.out.printf("%.1f -> %d%n", occur, occurrence.get(occur));
        }
    }
}
