import java.util.*;
public class _02_MatrixOfPalindromes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] input = scanner.nextLine().split("\\s+");
        int rows = Integer.parseInt(input[0]);
        int cols = Integer.parseInt(input[1]);
        String matrix[][] = new String [rows][cols];
        int firstLetter = 97;
        int k = 0;
        for (int i = 0; i <rows ; i++) {
            for (int j = 0; j < cols; j++) {
                    matrix[i][j] = "" + (char) firstLetter + (char) (firstLetter + k) + (char) firstLetter;
                k++;
            }
            firstLetter++;
            k = 0;
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
