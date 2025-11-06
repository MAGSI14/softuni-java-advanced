import java.util.*;
public class _01_UniqueUsernames {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Set<String> uniqueUsernames = new LinkedHashSet<>();
        for (int i = 0; i < n; i++) {
            String username = scanner.nextLine();
            uniqueUsernames.add(username);
        }
        for (String username:uniqueUsernames) {
            System.out.println(username);
        }
    }
}