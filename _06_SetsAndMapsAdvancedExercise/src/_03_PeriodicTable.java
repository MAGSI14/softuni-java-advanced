import java.util.*;
public class _03_PeriodicTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Set <String> set = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            String [] elements = scanner.nextLine().split("\\s+");
            for (int j = 0; j < elements.length; j++) {
                set.add(elements[j]);
            }
        }
        for (String element:set) {
            System.out.print(element + " ");
        }
    }
}
