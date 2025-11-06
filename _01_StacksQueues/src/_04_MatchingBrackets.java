import java.util.*;
public class _04_MatchingBrackets {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        Deque <Integer> indexes = new ArrayDeque<>();
        for (int i = 0; i < line.length(); i++) {
            if(line.charAt(i) == '('){
                indexes.push(i);
            } else if (line.charAt(i) == ')'){
                int openBracketIndex = indexes.pop();
                String expression = line.substring(openBracketIndex, i + 1);
                System.out.println(expression);
            }
        }
    }
}
