import java.util.*;
public class _02_SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        List <String> splits = Arrays.asList(line.split("\\s+"));
        Deque<String> info = new ArrayDeque<>();

        info.addAll(splits);
        int result = 0;
        if(splits.get(0).equals("+")){
            info.pop();
            info.pop();
            info.push(""+Math.abs(Integer.parseInt(splits.get(1))));
        } else if (splits.get(0).equals("-")){
            info.pop();
            info.pop();
            info.push("" + Integer.parseInt(splits.get(1)) * -1);
        }
        while(info.size() > 1) {
            int first = Integer.parseInt(info.pop());
            String s = info.pop();
            int second = Integer.parseInt(info.pop());

            if(s.equals("+")){
                result = first + second;
            } else if(s.equals("-")){
                result = first - second;
            }
            info.push("" + result);
        }
        System.out.println(result);
    }
}
