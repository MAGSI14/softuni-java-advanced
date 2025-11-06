package _01_OpinionPoll;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Map<String, Person> people = new TreeMap<>();
        for (int i = 1; i <= n; i++) {
            String [] personInfo = scanner.nextLine().split("\\s+");
            Person person = new Person(personInfo[0], Integer.parseInt(personInfo[1]));
            people.put(personInfo[0], person);
        }
        for (Person person:people.values()) {
            int currentPersonAge = person.getAge();
            if(person.CheckIfAbove30(currentPersonAge)){
                System.out.println(person.toStringPrint());
            }
        }
    }
}
