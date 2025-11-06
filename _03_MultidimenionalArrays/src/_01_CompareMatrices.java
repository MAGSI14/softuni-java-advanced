import java.util.*;
public class _01_CompareMatrices {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] input = scanner.nextLine().split("\\s+");
        int rows = Integer.parseInt(input[0]);
        int cols = Integer.parseInt(input[1]);
        int [][] matrix = new int [rows][cols];
        for (int i = 0; i < rows; i++) {
            String [] info = scanner.nextLine().split("\\s+");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = Integer.parseInt(info[j]);
            }
        }
        String [] input2 = scanner.nextLine().split("\\s+");
        int rows2 = Integer.parseInt(input2[0]);
        int cols2 = Integer.parseInt(input2[1]);
        int [][] matrix2 = new int [rows2][cols2];
        if(rows2!=rows || cols2!=cols){
            System.out.println("not equal");
            return;
        }
        boolean areEqual = true;
        for (int i = 0; i < rows2; i++) {
            String [] info = scanner.nextLine().split("\\s+");
            for (int j = 0; j < cols2; j++) {
                matrix2[i][j] = Integer.parseInt(info[j]);
            }
        }
        for (int i = 0; i < rows2; i++) {
            for (int j = 0; j < cols; j++) {
                if(matrix[i][j] != matrix2[i][j]){
                    areEqual = false;
                    break;
                }
            }
        }
        if(areEqual){
            System.out.println("equal");
        }else{
            System.out.println("not equal");
        }
    }
}