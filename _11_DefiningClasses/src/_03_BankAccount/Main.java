package _03_BankAccount;
import java.util.*;
public class Main {
    private static Map<Integer, BankAccount> accounts;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] command = scanner.nextLine().split(" ");
        accounts = new HashMap<>();
        String result = "";
        while (!command[0].equals("End")){
            switch (command[0]) {
                case "Create":
                    result = createAccount();
                    break;
                case "Deposit":
                    result = depositInAccount(command);
                    break;
                case "SetInterest":
                    result = setInterest(command);
                    break;
                case "GetInterest":
                    result = getInterest(command);
                    break;
            }
                    if(!result.isEmpty()) {
                        System.out.println(result);
                        result = "";
                    }
            command = scanner.nextLine().split(" ");
        }
    }
    private static String createAccount(){
        BankAccount bankAccount = new BankAccount();
        int id = bankAccount.getId();
        accounts.put(id, bankAccount);
        return String.format("Account ID%s created", id);
    }
    private static String depositInAccount(String [] command){
        int accountId = Integer.parseInt(command[1]);
        int amount = Integer.parseInt(command[2]);
        if(accounts.containsKey(accountId)){
            accounts.get(accountId).Deposit(amount);
            return String.format("Deposited %d to ID%d", amount, accountId);
        } else {
            return "Account does not exist";
        }
    }
    private static String setInterest(String [] command){
        double interest = Double.parseDouble(command[1]);
        BankAccount.setInterestRate(interest);
        return "";
    }
    private static String getInterest(String [] command) {
        int id = Integer.parseInt(command[1]);
        int years = Integer.parseInt(command[2]);
            if (!accounts.containsKey(id)) {
                return "Account does not exist";
            } else {
                BankAccount bankAccount = accounts.get(id);
                bankAccount.getInterest(id);
                double interest = bankAccount.getInterest(years);
                return String.format("%.2f", interest);
            }

    }
}
