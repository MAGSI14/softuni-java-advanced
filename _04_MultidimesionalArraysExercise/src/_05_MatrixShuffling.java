import java.util.*;
public class _05_MatrixShuffling {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] input = scanner.nextLine().split("\\s+");
        int rows = Integer.parseInt(input[0]);
        int cols = Integer.parseInt(input[1]);
        String [][] matrix = new String [rows][cols];
        for (int i = 0; i < rows; i++) {
            String [] info = scanner.nextLine().split("\\s+");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = info[j];
            }
        }
        String commands = scanner.nextLine();
        while(!commands.equals("END")) {
            String[] split = commands.split("\\s+");
            if (!split[0].equals("swap") || (Integer.parseInt(split[1]) > rows && Integer.parseInt(split[1])>=0) || Integer.parseInt(split[3]) > rows || Integer.parseInt(split[2]) > cols || Integer.parseInt(split[4]) > cols || split.length > 5){
                System.out.println("Invalid input!");
        }else{
                String first = matrix[Integer.parseInt(split[1])][Integer.parseInt(split[2])];
                matrix[Integer.parseInt(split[1])][Integer.parseInt(split[2])] = matrix[Integer.parseInt(split[3])][Integer.parseInt(split[4])];
                matrix[Integer.parseInt(split[3])][Integer.parseInt(split[4])] = first;
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        System.out.print(matrix[i][j] + " ");
                    }
                    System.out.println();
            }

            commands = scanner.nextLine();
        }

        }
    }
}
