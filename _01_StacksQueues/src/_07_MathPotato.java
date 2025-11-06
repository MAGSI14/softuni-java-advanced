import java.util.*;
public class _07_MathPotato {
    private static boolean isPrime(int num){
        if(num==1){
            return false;
        }
        for (int i = 2; i < num; i++) {
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        List<String> split = Arrays.asList(line.split("\\s+"));
        PriorityQueue<String> queue = new PriorityQueue<>();
        queue.addAll(split);
        int n = Integer.parseInt(scanner.nextLine());
        int currentSteps = 1;
        while (queue.size() > 1) {

            for (int i = 0; i < n; i++) {
                queue.offer(queue.poll());

            }
            if(isPrime(currentSteps)){
                System.out.println("Prime " + queue.peek());
            } else {
                System.out.println("Removed " + queue.poll());
            }
            currentSteps++;
        }
            System.out.println("Last is " + queue.peek());


    }
}
