import java.util.*;
public class _03_DecimalToBinary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Deque<String> binary = new ArrayDeque<>();
        if (n == 0) {
            System.out.println(0);
        } else {
            while (n > 0) {
                if (n % 2 == 1) {
                    binary.push("" + 1);
                } else {
                    binary.push("" + 0);
                }
                n /= 2;
            }
            while (!binary.isEmpty()) {
                System.out.print(binary.pop());
            }
        }
    }
}
