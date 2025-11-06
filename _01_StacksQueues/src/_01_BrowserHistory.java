import java.util.*;
public class _01_BrowserHistory {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deque<String> history = new ArrayDeque<>();
        String currentURL = scanner.nextLine();
        while(!currentURL.equals("Home")){

            if(!currentURL.equals("back")){
                System.out.println(currentURL);
                history.push(currentURL);
            }

            if(currentURL.equals("back")){
                if(history.isEmpty() || history.size() == 1){
                    System.out.println("no previous URLs");
                } else {
                    history.pop();
                    System.out.println(history.peek());
                }
            }

            currentURL = scanner.nextLine();

        }
    }
}
