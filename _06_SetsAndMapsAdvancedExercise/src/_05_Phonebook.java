import java.util.*;
public class _05_Phonebook {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputData = scanner.nextLine();
        Map<String, String> phonebook= new HashMap<>();
        while(!inputData.equals("search")){
            String [] data = inputData.split("-");
            phonebook.put(data[0], data[1]);
            inputData = scanner.nextLine();
        }
        String searchByName = scanner.nextLine();
        while(!searchByName.equals("stop")){
            if(phonebook.keySet().contains(searchByName)){
                System.out.println(searchByName + " -> " + phonebook.get(searchByName));
            }else {
                System.out.println("Contact " + searchByName + " does not exist.");
            }
            searchByName = scanner.nextLine();
        }
    }
}
