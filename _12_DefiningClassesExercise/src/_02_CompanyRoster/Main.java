package _02_CompanyRoster;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        List <Double> list = new ArrayList<>();
        Map<String, List<Double>> map = new TreeMap<>();
        for (int i = 1; i <= n; i++) {
            String [] info = scanner.nextLine().split(" ");
            String name = info[0];
            double salary =  Double.parseDouble(info[1]);
            String position = info[2];
            String department = info[3];
            Employee employee = new Employee(name, salary, position, department);
            if(info.length>4 && info.length<6){
                employee.setEmail(info[4]);
            } else if (info.length>5){
                employee.setAge(Integer.parseInt(info[5]));
            }
            //if(!map.keySet().contains(department)){
              //  map.put(department, employee.getSalary());
            //} //else {
                //map.put(department, currentSalary+employee.getSalary());
                //int currentOccur = occurences.get(department);
                //occurences.put(department, currentOccur+1);
            //}
        }
        //for (String dep:map.keySet()) {
          //  for (int occur:occurences.get(dep)) {

           // }
        //}
    }
}
