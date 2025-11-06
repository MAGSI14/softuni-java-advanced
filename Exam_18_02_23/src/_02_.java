import java.util.*;
public class _02_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] rowsAndCols = Arrays.stream(scanner.nextLine().split("\\s+"))
                .mapToInt(n -> Integer.parseInt(n))
                .toArray();
        int rows = rowsAndCols[0];
        int cols = rowsAndCols[1];
        String[][] matrix = new String[rows][cols];
        for (int i = 0; i < rows; i++) {
            String[] row = scanner.nextLine().split("\\s+");
            matrix[i] = row;
        }
        int currentX = 0;
        int currentY = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j].equals("B")) {
                    currentX = i;
                    currentY = j;
                    break;
                }
            }
        }
        int touchedOpponents = 0;
        int countMovements = 0;
        String command = scanner.nextLine();
        while (!command.equals("Finish")) {
            if (command.equals("up")) {
                if (currentX > 0) {
                    countMovements++;
                    currentX--;
                    if (matrix[currentX][currentY].equals("O")) {
                        currentX++;
                        countMovements--;
                    } else if (matrix[currentX][currentY].equals("P")) {
                        touchedOpponents++;
                        matrix[currentX][currentY] = "-";
                    }
                }
            } else if (command.equals("down")) {
                if (currentX < matrix.length - 1) {
                    countMovements++;
                    currentX++;
                    if (matrix[currentX][currentY].equals("O")) {
                        currentX--;
                        countMovements--;
                    } else if (matrix[currentX][currentY].equals("P")) {
                        touchedOpponents++;
                        matrix[currentX][currentY] = "-";
                    }
                }
            } else if (command.equals("left")) {
                if (currentY > 0) {
                    countMovements++;
                    currentY--;
                    if (matrix[currentX][currentY].equals("O")) {
                        currentY++;
                        countMovements--;
                    } else if (matrix[currentX][currentY].equals("P")) {
                        touchedOpponents++;
                        matrix[currentX][currentY] = "-";
                    }
                }
            } else if (command.equals("right")) {
                if (currentY < matrix[0].length - 1) {
                    countMovements++;
                    currentY++;
                    if (matrix[currentX][currentY].equals("O")) {
                        currentY--;
                        countMovements--;
                    } else if (matrix[currentX][currentY].equals("P")) {
                        touchedOpponents++;
                        matrix[currentX][currentY] = "-";
                    }
                }
            }
                if (touchedOpponents == 3) {
                    break;
                }

                command = scanner.nextLine();
        }
            System.out.println("Game over!");
            System.out.printf("Touched opponents: %d Moves made: %d", touchedOpponents, countMovements);
    }
}
