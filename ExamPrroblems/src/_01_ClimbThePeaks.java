import java.util.*;
public class _01_ClimbThePeaks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] firstLine = scanner.nextLine().split(", ");
        String [] secondLine = scanner.nextLine().split(", ");
        Deque<Integer> foodPortions = new ArrayDeque<>();
        Queue<Integer> stamina = new ArrayDeque<>();
        for (int i = 0; i < firstLine.length; i++) {
            foodPortions.push(Integer.parseInt(firstLine[i]));
            stamina.offer(Integer.parseInt(secondLine[i]));
        }
        Map <Integer, String> peeksAndDifficulty= new LinkedHashMap<>();
        peeksAndDifficulty.put(1, "Vihren");
        peeksAndDifficulty.put(2, "Kutelo");
        peeksAndDifficulty.put(3, "Banski Suhodol");
        peeksAndDifficulty.put(4, "Polezhan");
        peeksAndDifficulty.put(5, "Kamenitza");
        int spentDays = 0;
        int power = 0;
        int sequence = 1;
        int complete = 0;
        while(spentDays<7 && !foodPortions.isEmpty() && !stamina.isEmpty() && sequence <=5) {
            power = foodPortions.peek() + stamina.peek();
            switch (sequence) {
                case 1:
                if (power >= 80) {
                    sequence++;
                    complete++;
                } else {
                    spentDays++;
                }
                    foodPortions.pop();
                    stamina.poll();
                break;
                case 2:
                    if (power >= 90) {
                        sequence++;
                        complete++;
                    } else {
                        spentDays++;

                    }
                    foodPortions.pop();
                    stamina.poll();
                    break;
                    case 3:
                        if (power >= 100) {
                            sequence++;
                            complete++;
                        } else {
                            spentDays++;

                        }
                        foodPortions.pop();
                        stamina.poll();
                        break;
                case 4:
                    if (power >= 60) {
                        sequence++;
                        complete++;
                    } else {
                        spentDays++;
                    }
                    foodPortions.pop();
                    stamina.poll();
                    break;
                case 5:
                    if (power >= 70) {
                        System.out.println("Alex did it! He climbed all top five Pirin peaks in one week -> @FIVEinAWEEK");
                        System.out.println("Conquered peaks:");
                        System.out.println("Vihren");
                        System.out.println("Kutelo");
                        System.out.println("Banski Suhodol");
                        System.out.println("Polezhan");
                        System.out.println("Kamenitza");
                        sequence++;
                        complete++;
                    } else {
                        spentDays++;
                    }
                    foodPortions.pop();
                    stamina.poll();
                    break;
                default:
            }
        }
        if(complete<5) {
            System.out.println("Alex failed! He has to organize his journey better next time -> @PIRINWINS");
            int counter = 1;
            if (complete >= 1 && spentDays <= 7) {
                System.out.println("Conquered peaks:");
                while (complete >= counter) {
                    if (counter == 1) {
                        System.out.println(peeksAndDifficulty.get(1));
                    } else if (counter == 2) {
                        System.out.println(peeksAndDifficulty.get(2));
                    } else if (counter == 3) {
                        System.out.println(peeksAndDifficulty.get(3));
                    } else if (counter == 4) {
                        System.out.println(peeksAndDifficulty.get(4));
                    }
                    counter++;
                }
            }
        }
    }
}