import java.util.*;
public class _03_DiagonalDifference {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = Integer.parseInt(scanner.nextLine());
        int [][] matrix = new int[size][size];
        for (int i = 0; i < size; i++) {
            String [] input = scanner.nextLine().split("\\s+");
            for (int j = 0; j < size; j++) {
                matrix[i][j] = Integer.parseInt(input[j]);
            }
        }
        int sumTopDiag = 0;
        for (int i = 0; i < size; i++) {
            sumTopDiag += matrix[i][i];
        }
        int sumBottomDiag = 0;
        for (int i = size - 1, j = 0; i >= 0; i--, j++) {
            sumBottomDiag +=matrix[i][j];
        }
        System.out.println(Math.abs(sumTopDiag - sumBottomDiag));
    }
}
