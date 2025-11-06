import java.util.*;
public class _05_MaximumSumOf2X2Matrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] rowsNCols = scanner.nextLine().split(", ");
        int rows = Integer.parseInt(rowsNCols[0]);
        int cols = Integer.parseInt(rowsNCols[1]);
        int [][] matrix = new int [rows][cols];
        for (int i = 0; i < rows; i++) {
            String [] input = scanner.nextLine().split(", ");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = Integer.parseInt(input[j]);
            }
        }
        int maxSum = Integer.MIN_VALUE;
        int topLeftCorner = 0;
        int topRightCorner = 0;
        int bottomLeftCorner = 0;
        int bottomRightCorner = 0;
        for (int i = 0; i < rows -1; i++) {
            for (int j = 0; j < cols - 1; j++) {
                int currentSum = matrix[i][j] + matrix[i][j+1] + matrix[i+1][j] + matrix[i+1][j+1];
                if(currentSum>maxSum){
                    maxSum = currentSum;
                    topLeftCorner = matrix[i][j];
                    topRightCorner = matrix[i][j+1];
                    bottomLeftCorner = matrix[i+1][j];
                    bottomRightCorner = matrix[i+1][j+1];
                }
            }
        }
        System.out.println(topLeftCorner + " " + topRightCorner);
        System.out.println(bottomLeftCorner + " " + bottomRightCorner);
        System.out.println(maxSum);
    }
}
