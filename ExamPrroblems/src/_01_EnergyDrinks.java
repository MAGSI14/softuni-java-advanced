import java.util.*;
public class _01_EnergyDrinks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] caffeine = Arrays.stream(scanner.nextLine().split(", "))
                .mapToInt(n -> Integer.parseInt(n))
                .toArray();
        int[] energyDrinks = Arrays.stream(scanner.nextLine().split(", "))
                .mapToInt(n -> Integer.parseInt(n))
                .toArray();
        Deque<Integer> caffeineStack = new ArrayDeque<>();
        Deque<Integer> energyDrinksQueue = new ArrayDeque<>();
        for (int i = 0; i < caffeine.length; i++) {
            caffeineStack.push(caffeine[i]);
        }
        for (int i = 0; i < energyDrinks.length; i++) {
            energyDrinksQueue.offer(energyDrinks[i]);
        }
        int mgConsumed = 0;
        while (!caffeineStack.isEmpty() && !energyDrinksQueue.isEmpty()) {
            int currentMg = caffeineStack.peek() * energyDrinksQueue.peek();
            int possiblyConsumed = caffeineStack.peek() * energyDrinksQueue.peek() + mgConsumed;
            if (possiblyConsumed < 300) {
                mgConsumed += currentMg;
                energyDrinksQueue.poll();
                caffeineStack.pop();
            } else {
                mgConsumed -= 30;
                caffeineStack.pop();
                int toTheBack = energyDrinksQueue.peek();
                energyDrinksQueue.poll();
                energyDrinksQueue.offer(toTheBack);
            }
        }
        if (energyDrinksQueue.size() > 0) {
            String joined = String.join(", ", energyDrinksQueue.toString()).replaceAll("\\[", "");
            joined = joined.replaceAll("\\]", "");
            System.out.printf("Drinks left: %s%n", joined);
        } else {
            System.out.println("At least Stamat wasn't exceeding the maximum caffeine.");
        }
        System.out.printf("Stamat is going to sleep with %d mg caffeine.", mgConsumed);
    }
}
