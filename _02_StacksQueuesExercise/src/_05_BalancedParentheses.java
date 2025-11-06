import java.util.*;
public class _05_BalancedParentheses {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        char [] symbol = input.toCharArray();
        Deque<Character> openBracketsStack = new ArrayDeque<>();
        Deque<Character> closeBracketsQueue = new ArrayDeque<>();
        boolean flag = false;
        for (char bracket : symbol) {
            if (bracket == '(' || bracket == '[' || bracket == '{') {
                openBracketsStack.push(bracket);
            } else if (bracket == ')' || bracket == ']' || bracket == '}') {
                closeBracketsQueue.offer(bracket);
            }
        }
        if(openBracketsStack.size() == closeBracketsQueue.size()) {
            while (openBracketsStack.size()>0) {
                if (openBracketsStack.peek().equals('(') && closeBracketsQueue.peek().equals(')')) {
                    flag = true;
                    openBracketsStack.pop();
                    closeBracketsQueue.poll();
                } else if (openBracketsStack.peek().equals('[') && closeBracketsQueue.peek().equals(']')) {
                    flag = true;
                    openBracketsStack.pop();
                    closeBracketsQueue.poll();
                } else if (openBracketsStack.peek().equals('{') && closeBracketsQueue.peek().equals('}')) {
                    flag = true;
                    openBracketsStack.pop();
                    closeBracketsQueue.poll();
                }else {
                    flag = false;
                    break;
                }
            }
        }
        if(flag ==true){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}
