import java.util.*;
import java.util.stream.Stream;

public class _02_SetsOfElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] NM = scanner.nextLine().split("\\s+");
        Set<Integer> firstSet = new LinkedHashSet<>();
        Set<Integer> secondSet = new LinkedHashSet<>();
        for (int i = 0; i < Integer.parseInt(NM[0]); i++) {
            int input = Integer.parseInt(scanner.nextLine());
            firstSet.add(input);
        }
        for (int i = 0; i < Integer.parseInt(NM[1]); i++) {
            int input = Integer.parseInt(scanner.nextLine());
            secondSet.add(input);
        }
        for (int element:firstSet) {
            for (int element2:secondSet) {
                if(element == element2){
                    System.out.print(element + " ");
                }
            }
        }
    }
}
