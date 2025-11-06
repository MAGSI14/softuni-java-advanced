import java.util.*;

public class _01_FillTheMatrix {
    public static void methodA(int [][] matrix, int rows){
        int numbers = rows;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < rows; j++) {
                matrix[i][j] = 1 + i + j * numbers;
            }
        }
    }
    public static void methodB(int [][] matrix, int rows){
        int numbers = rows;
        int increase = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < rows; j+=2) {
                matrix[i][j] = 1 + i + j * numbers;
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 1; j < rows; j+=2) {
                matrix[i][j] = numbers - i + j * numbers;
            }
        }
    }
    public static void print (int matrix[][], int rows){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] input = scanner.nextLine().split(", ");
        int rows = Integer.parseInt(input[0]);
        String method = input[1];
        int matrix [][] = new int [rows][rows];
        if(method.equals("A")){
            methodA(matrix, rows);
        } else{
            methodB(matrix, rows);
        }
        print(matrix, rows);
    }
}