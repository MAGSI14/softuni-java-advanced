import java.util.*;
public class _02_BasicStackOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String commands = scanner.nextLine();
        String [] sp = commands.split("\\s+");
        int N = Integer.parseInt(sp[0]);
        int S = Integer.parseInt(sp[1]);
        int X = Integer.parseInt(sp[2]);
        String line = scanner.nextLine();
        String [] numbers = line.split("\\s+");
        Deque <Integer> stack = new ArrayDeque<>();
        Deque <Integer> secondStack = new ArrayDeque<>();
        for (int i = 0; i < N; i++) {
            stack.push(Integer.parseInt(numbers[i]));
            secondStack.push(Integer.parseInt(numbers[i]));
        }
        for (int i = 1; i <= S; i++) {
            stack.pop();
            secondStack.pop();
        }
        boolean flag = false;
        int min = Integer.MAX_VALUE;
        while (stack.size()>0){
            if (X == stack.peek()) {
                flag = true;
                break;
            } else {
                stack.pop();
                flag = false;
            }
        }
        if(secondStack.isEmpty()){
            System.out.println("0");
        }else{
            if(flag==true){
                System.out.println("true");
            } else {
                for (int j = 0; j < secondStack.size(); j++) {
                    if (secondStack.peek() < min) {
                        min = secondStack.peek();

                    }

                }
                System.out.println(min);
            }
        }
    }
}
