import java.util.*;
public class _04_CountSymbols {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char [] input = scanner.nextLine().toCharArray();
        Map <Character, Integer> mappedElemets = new TreeMap<>();
        for (int i = 0; i < input.length; i++) {
            if(!mappedElemets.keySet().contains(input[i])){
                mappedElemets.put(input[i], 1);
            }else {
                mappedElemets.put(input[i], mappedElemets.get(input[i]) + 1);
            }
        }
        for (char element:mappedElemets.keySet()) {
            System.out.printf("%s: %d time/s%n", element, mappedElemets.get(element));
        }
    }
}
