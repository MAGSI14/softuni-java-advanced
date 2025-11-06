import java.util.*;
public class _01_KAT {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] licensePlates = Arrays.stream(scanner.nextLine().split(", "))
                .mapToInt(n -> Integer.parseInt(n))
                .toArray();
        int[] cars = Arrays.stream(scanner.nextLine().split(", "))
                .mapToInt(n -> Integer.parseInt(n))
                .toArray();
        Deque<Integer> licenceQueue = new ArrayDeque<>();
        for (int n:licensePlates) {
            licenceQueue.offer(n);
        }
        Deque<Integer> carsStack = new ArrayDeque<>();

        for (int k:cars) {
            carsStack.push(k);
        }
        int registeredCars = 0;
        int daysNeeded = 0;
        while (!licenceQueue.isEmpty() && !carsStack.isEmpty()){
            if(licenceQueue.peek() == carsStack.peek()*2){
                registeredCars+=carsStack.peek();
                licenceQueue.pop();
                carsStack.poll();
            } else if(licenceQueue.peek() > carsStack.peek()*2){
                registeredCars+=carsStack.peek();
                licenceQueue.offer(licenceQueue.peek() - carsStack.peek()*2);
                licenceQueue.poll();
                carsStack.pop();
            } else if (carsStack.peek()*2>licenceQueue.peek()) {
                int currentCars = carsStack.peek();
                registeredCars+=licenceQueue.peek()/2;
                carsStack.pop();
                carsStack.addFirst(currentCars-licenceQueue.peek()/2);
                licenceQueue.poll();
            }
            daysNeeded++;
        }
        int leftLicencePlates = 0;
        int leftCars = 0;
        System.out.println(registeredCars + " cars were registered for " + daysNeeded + " days!");
        if(licenceQueue.isEmpty()&&carsStack.isEmpty()){
            System.out.println("Good job! There is no queue in front of the KAT!");
        } else if(!licenceQueue.isEmpty() && carsStack.isEmpty()){
            while (!licenceQueue.isEmpty()){
                leftLicencePlates += licenceQueue.poll();
            }
            System.out.println(leftLicencePlates + " license plates remain!");
        } else if(!carsStack.isEmpty() && licenceQueue.isEmpty()){
            while (!carsStack.isEmpty()){
                leftCars+=carsStack.pop();
            }
            System.out.println(leftCars + " cars remain without license plates!");
        }

    }
}
