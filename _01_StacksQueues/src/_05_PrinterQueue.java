import java.util.*;
public class _05_PrinterQueue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        Deque<String> queue = new ArrayDeque<>();
        while(!line.equals("print")){
            if(!line.equals("cancel")){
                queue.offer(line);
            } else {
                if(queue.size() >= 1) {
                    String peek = queue.peek();
                    queue.poll();
                    System.out.println("Canceled " + peek);
                } else {
                    System.out.println("Printer is on standby");
                }
            }
            line  = scanner.nextLine();
            if(line.equals("print")){
                while(queue.size() > 0) {
                    System.out.println(queue.poll());
                }
            }
        }
    }
}
