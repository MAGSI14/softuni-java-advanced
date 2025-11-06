import java.util.*;
public class _01_ItsChocolateTime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] milkValue = Arrays.stream(scanner.nextLine().split("\\s+"))
                .mapToDouble(v -> Double.parseDouble(v))
                .toArray();
        double[] cacaoValue = Arrays.stream(scanner.nextLine().split("\\s+"))
                .mapToDouble(v -> Double.parseDouble(v))
                .toArray();
        Deque<Double> milkQueue = new ArrayDeque<>();
        Deque<Double> cacaoStack = new ArrayDeque<>();
        for (int i = 0; i < milkValue.length; i++) {
            milkQueue.offer(milkValue[i]);
        }
        for (int i = 0; i < cacaoValue.length; i++) {
            cacaoStack.push(cacaoValue[i]);
        }
        Map<String, Integer> preparedChocolates = new TreeMap<>();
        while (!milkQueue.isEmpty() && !cacaoStack.isEmpty()) {
            double chocolate = cacaoStack.peek() / (cacaoStack.peek() + milkQueue.peek());
            if (chocolate == 0.3) {
                if (!preparedChocolates.keySet().contains("Milk Chocolate")) {
                    preparedChocolates.put("Milk Chocolate", 1);
                } else {
                    preparedChocolates.put("Milk Chocolate", preparedChocolates.get("Milk Chocolate") + 1);
                }
                milkQueue.poll();
                cacaoStack.pop();
            } else if (chocolate == 0.5) {
                    if (!preparedChocolates.keySet().contains("Dark Chocolate")) {
                        preparedChocolates.put("Dark Chocolate", 1);
                    } else {
                        preparedChocolates.put("Dark Chocolate", preparedChocolates.get("Dark Chocolate") + 1);
                    }
                    milkQueue.poll();
                    cacaoStack.pop();
            } else if (chocolate == 1) {
                    if (!preparedChocolates.keySet().contains("Baking Chocolate")) {
                        preparedChocolates.put("Baking Chocolate", 1);
                    } else {
                        preparedChocolates.put("Baking Chocolate", preparedChocolates.get("Baking Chocolate") + 1);
                    }
                    milkQueue.poll();
                    cacaoStack.pop();
            } else {
                cacaoStack.pop();
                double currentMilkVal = milkQueue.pop() + 10;
                milkQueue.offer(currentMilkVal);
            }
        }
        if(preparedChocolates.keySet().size() == 3){
            System.out.println("It’s a Chocolate Time. All chocolate types are prepared.");
        } else{
            System.out.println("Sorry, but you didn't succeed to prepare all types of chocolates.");
        }
        for (String chocolate: preparedChocolates.keySet()) {
            System.out.printf("# %s --> %d%n", chocolate, preparedChocolates.get(chocolate));
        }
    }
}
