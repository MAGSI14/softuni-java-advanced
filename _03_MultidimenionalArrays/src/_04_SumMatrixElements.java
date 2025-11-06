import java.util.*;
public class _04_SumMatrixElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] dimensions = scanner.nextLine().split(", ");
        int rows = Integer.parseInt(dimensions[0]);
        int cols = Integer.parseInt(dimensions[1]);
        int sum = 0;
        for (int i = 0; i < rows; i++) {
            String [] input = scanner.nextLine().split(", ");
            for (int j = 0; j < cols; j++) {
                sum+=Integer.parseInt(input[j]);
            }
        }
        System.out.println(rows);
        System.out.println(cols);
        System.out.println(sum);
    }
}
