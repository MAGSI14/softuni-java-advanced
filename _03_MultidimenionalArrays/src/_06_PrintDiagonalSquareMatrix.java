import java.util.*;
public class _06_PrintDiagonalSquareMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rowsAndCols = Integer.parseInt(scanner.nextLine());
        int [][] matrix = new int [rowsAndCols][rowsAndCols];
        for (int i = 0; i < rowsAndCols; i++) {
            String [] input = scanner.nextLine().split("\\s+");
            for (int j = 0; j < rowsAndCols; j++) {
                matrix[i][j] = Integer.parseInt(input[j]);
            }
        }
        for (int i = 0; i < rowsAndCols; i++) {
            System.out.print(matrix[i][i] + " ");
        }
        System.out.println();
        for (int row = rowsAndCols - 1, col = 0; row >=0; row--, col++) {
            System.out.print(matrix[row][col] + " ");
        }
    }
}
