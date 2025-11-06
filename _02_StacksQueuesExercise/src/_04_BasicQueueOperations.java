import java.util.*;
public class _04_BasicQueueOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String commands = scanner.nextLine();
        String [] split = commands.split("\\s+");
        int n = Integer.parseInt(split[0]);
        int s = Integer.parseInt(split[1]);
        int x = Integer.parseInt(split[2]);
        String line = scanner.nextLine();
        String[] nums = line.split("\\s+");
        Deque<Integer> numbers = new ArrayDeque<>();
        Deque <Integer> second = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            numbers.add(Integer.parseInt(nums[i]));
            second.add(Integer.parseInt(nums[i]));
        }
        for (int i = 0; i < s; i++) {
            numbers.poll();
            second.poll();
        }
        int min = Integer.MAX_VALUE;
        boolean flag = false;
        while(numbers.size()>0){
            if(numbers.peek() == x){
                flag = true;
                break;
            } else {
                numbers.poll();
                flag = false;
            }
            }
        if(second.isEmpty()){
            System.out.println("0");
        } else {
            if(flag == true){
                System.out.println(true);
            } else {
                while(second.size()>0){
                    if(second.peek()<min){
                        min = second.peek();
                    }
                    second.poll();
                }
                System.out.println(min);
            }
        }
        }

    }
