import java.util.*;
public class _02_PositionsOf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] dimensions = scanner.nextLine().split("\\s+");
        int rows = Integer.parseInt(dimensions[0]);
        int cols = Integer.parseInt(dimensions[1]);
        int [][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            String [] input = scanner.nextLine().split("\\s+");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = Integer.parseInt(input[j]);
            }
        }
        boolean isFound = false;
        int search = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(matrix[i][j] == search){
                    isFound = true;
                    System.out.println(i + " " + j);
                }
            }
        }
        if(!isFound){
            System.out.println("not found");
        }
    }
}
