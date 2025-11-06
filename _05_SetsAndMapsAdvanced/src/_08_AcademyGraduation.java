import java.util.*;
public class _08_AcademyGraduation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Map<String, Double> gradePerPerson = new TreeMap<>(); 
        for (int i = 0; i < n; i++) {
            String name = scanner.nextLine();
            String [] gr = scanner.nextLine().split(" ");
            Double [] grades = new Double[gr.length];
            Double average = 0.0;
            for (int j = 0; j < gr.length; j++) {
                grades[j] = Double.parseDouble(gr[j]);
                average+=grades[j];
            }
             average /=grades.length;
            gradePerPerson.put(name, average);
        }
        for (String name: gradePerPerson.keySet()) {
            System.out.printf("%s is graduated with %f%n",name, gradePerPerson.get(name));
        }
    }
}
