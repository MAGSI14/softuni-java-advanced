import java.util.*;
public class _03_IntersectionOfTwoMatrices {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rows = Integer.parseInt(scanner.nextLine());
        int cols = Integer.parseInt(scanner.nextLine());
        String [][] matrixA = new String[rows][cols];
        for (int i = 0; i < rows; i++) {
            String [] input = scanner.nextLine().split("\\s+");
            for (int j = 0; j < cols; j++) {
                matrixA[i][j] = input[j];
            }
        }
        String [][] matrixB = new String[rows][cols];
        for (int i = 0; i < rows; i++) {
            String [] input = scanner.nextLine().split("\\s+");
            for (int j = 0; j < cols; j++) {
                matrixB[i][j] = input[j];
            }
        }
        String [][] matrixC = new String[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(matrixA[i][j].equals(matrixB[i][j])){
                    matrixC[i][j] = matrixA[i][j];
                } else {
                    matrixC[i][j] = "*";
                }
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrixC[i][j] + " ");
            }
            System.out.println();
        }
    }
}
