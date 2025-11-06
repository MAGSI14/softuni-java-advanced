import java.util.*;
public class _08_BrowserHistoryUpdate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deque<String> history = new ArrayDeque<>();
        String currentURL = scanner.nextLine();
        while (!currentURL.equals("Home")) {

            if (!currentURL.equals("back") || !currentURL.equals("forward")) {
                System.out.println(currentURL);
                history.push(currentURL);
            }
            String last = "";
            if (currentURL.equals("back")) {
                last = history.peek();
                if (history.isEmpty() || history.size() == 1) {
                    System.out.println("no previous URLs");
                } else {
                    history.poll();
                    System.out.println(history.peek());
                }
            } else if (currentURL.equals("forward")) {
                if (history.isEmpty() || history.size() == 1) {
                    System.out.println("no next URLs");
                } else {
                    history.offer(last);
                    System.out.println(history.peek());
                }
            }
            currentURL = scanner.nextLine();
        }
    }
}
