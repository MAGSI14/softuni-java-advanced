import java.util.*;
public class _06_HotPotato {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        List <String> split = Arrays.asList(line.split("\\s+"));
        Deque <String> queue = new ArrayDeque<>();
        queue.addAll(split);
        int n = Integer.parseInt(scanner.nextLine());
        while(queue.size() > 1){
            for (int i = 0; i < n; i++) {
                queue.offer(queue.poll());
                
            }
            System.out.println("Removed " + queue.poll());
            String prime = queue.peek();
           // System.out.println("Prime " + prime);

        }
        System.out.println("Last is " + queue.peek());
    }
}
