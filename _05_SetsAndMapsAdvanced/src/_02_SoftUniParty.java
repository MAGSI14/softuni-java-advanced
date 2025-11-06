import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.*;
public class _02_SoftUniParty {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String guestList = scanner.nextLine();
        Set<String> listOfGuests = new TreeSet<>();
        while(!guestList.equals("PARTY")){
            listOfGuests.add(guestList);
            guestList = scanner.nextLine();
        }
        String guestsThatCame = scanner.nextLine();
        while(!guestsThatCame.equals("END")){
            listOfGuests.remove(guestsThatCame);
            guestsThatCame = scanner.nextLine();
        }
        System.out.println(listOfGuests.size());
        for (String guest:listOfGuests) {
            System.out.println(guest);
        }
    }
}
