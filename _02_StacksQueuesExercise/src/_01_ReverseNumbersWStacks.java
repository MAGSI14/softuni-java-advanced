import java.util.*;
public class _01_ReverseNumbersWStacks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        String [] nums = line.split("\\s+");
        Deque <String> stack = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            stack.push(nums[i]);
        }
        while(stack.size() >0) {
            System.out.print(stack.pop() + " ");
        }
    }
}