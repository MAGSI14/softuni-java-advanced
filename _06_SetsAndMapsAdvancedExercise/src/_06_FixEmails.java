import java.util.*;
public class _06_FixEmails {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        String email = scanner.nextLine();
        Map<String, String> nameAndEmail= new HashMap<>();
        while(!name.equals("stop") && !email.equals("stop")){
                if(!email.contains(".com") && !email.contains(".us") && !email.contains(".uk")){
                    nameAndEmail.put(name, email);
            }
            name = scanner.nextLine();
                if(name.equals("stop")){
                    break;
                }
            email = scanner.nextLine();
        }
        for (String key: nameAndEmail.keySet()) {
            System.out.println(key + " -> " + nameAndEmail.get(key));
        }
    }
}
