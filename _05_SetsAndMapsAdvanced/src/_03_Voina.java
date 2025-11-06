import java.util.*;
public class _03_Voina {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] first = scanner.nextLine().split(" ");
        Set <Integer> firstPlayerDeck = new LinkedHashSet<>();
        for (int i = 0; i < first.length; i++) {
            firstPlayerDeck.add(Integer.parseInt(first[i]));
        }
        String [] second = scanner.nextLine().split(" ");
        Set <Integer> secondPlayerDeck = new LinkedHashSet<>();
        for (int i = 0; i < second.length; i++) {
            secondPlayerDeck.add(Integer.parseInt(second[i]));
        }
        int rounds = 0;
        boolean flag = false;
        while(rounds<50){
            if(firstPlayerDeck.size()>0 && secondPlayerDeck.size()>0){
                int firstNumber = firstPlayerDeck.iterator().next();
                int secondNumber = secondPlayerDeck.iterator().next();
                secondPlayerDeck.remove(secondNumber);
                firstPlayerDeck.remove(firstNumber);
                if (firstNumber > secondNumber) {
                    firstPlayerDeck.add(firstNumber);
                    firstPlayerDeck.add(secondNumber);
                } else if (firstNumber < secondNumber) {
                    secondPlayerDeck.add(firstNumber);
                    secondPlayerDeck.add(secondNumber);
                } else if(firstNumber==secondNumber){
                    firstPlayerDeck.add(firstNumber);
                    secondPlayerDeck.add(secondNumber);
                }
                rounds++;
            } else if(firstPlayerDeck.isEmpty() && secondPlayerDeck.isEmpty()){
                System.out.println("Draw!");
                flag = true;
                break;
            } else if (secondPlayerDeck.isEmpty()){
                System.out.println("First player win!");
                flag = true;
                break;
            } else if(firstPlayerDeck.isEmpty()){
                System.out.println("Second player win!");
                flag = true;
                break;
            }
        }
        if(!flag) {
            if (firstPlayerDeck.size() > secondPlayerDeck.size()) {
                System.out.println("First player win!");
            } else if (secondPlayerDeck.size() > firstPlayerDeck.size()) {
                System.out.println("Second player win!");
            } else if (secondPlayerDeck.size() == firstPlayerDeck.size()){
                System.out.println("Draw!");
            }
        }
    }
}
