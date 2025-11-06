import java.util.*;
public class _05_AverageStudentsGrades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, ArrayList<Double>> students = new TreeMap<>();
        int n = Integer.parseInt(scanner.nextLine());
        while(n>0){
            String [] studentInfo = scanner.nextLine().split("\\s+");
            Double grade = Double.parseDouble(studentInfo[1]);
            if(!students.containsKey(studentInfo[0])) {
                students.put(studentInfo[0], new ArrayList<>());
                students.get(studentInfo[0]).add(grade);
            } else{
                students.get(studentInfo[0]).add(grade);
            }
            n--;
        }
        for (String student: students.keySet()) {
            System.out.print(student + " -> ");
            int size = students.get(student).size();
            List <Double> values =  students.get(student);
            Double average = 0.0;
            for (int i = 0; i < size; i++) {
                System.out.printf("%.2f ",values.get(i));
                average +=values.get(i);
            }
            System.out.printf("(avg: %.2f)%n", average/size);
        }
    }
}
