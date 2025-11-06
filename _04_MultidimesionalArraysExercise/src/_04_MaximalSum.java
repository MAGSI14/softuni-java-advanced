import java.util.*;
public class _04_MaximalSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] rowsNCols = scanner.nextLine().split("\\s+");
        int rows = Integer.parseInt(rowsNCols[0]);
        int cols = Integer.parseInt(rowsNCols[1]);
        int [][] matrix = new int [rows][cols];
        for (int i = 0; i < rows; i++) {
            String [] input = scanner.nextLine().split("\\s+");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = Integer.parseInt(input[j]);
            }
        }
        int maxSum = Integer.MIN_VALUE;
        int topLeft = 0;
        int topMiddle = 0;
        int topRight = 0;
        int midLeft = 0;
        int midMiddle = 0;
        int midRight = 0;
        int bottomLeft = 0;
        int bottomMiddle = 0;
        int bottomRight = 0;
        for (int i = 0; i < rows - 2; i++) {
            for (int j = 0; j < cols - 2; j++) {
                int currentSum = matrix[i][j] + matrix[i][j+1] + matrix[i][j+2]+ matrix[i+1][j] + matrix[i+1][j+1] + matrix[i+1][j+2]+ matrix[i+2][j] + matrix[i+2][j+1] + matrix[i+2][j+2];
                if(maxSum<currentSum){
                    maxSum = currentSum;
                    topLeft = matrix[i][j];
                    topMiddle = matrix[i][j+1];
                    topRight = matrix[i][j+2];
                    midLeft = matrix[i+1][j];
                    midMiddle = matrix[i+1][j+1];
                    midRight = matrix[i+1][j+2];
                    bottomLeft = matrix[i+2][j];
                    bottomMiddle =matrix[i+2][j+1];
                    bottomRight = matrix[i+2][j+2];
                }
            }
        }
        System.out.println("Sum = " + maxSum);
        System.out.println(topLeft + " " + topMiddle + " " + topRight);
        System.out.println(midLeft + " " + midMiddle + " " + midRight);
        System.out.println(bottomLeft + " " + bottomMiddle + " " + bottomRight);

    }
}
