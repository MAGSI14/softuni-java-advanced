import java.util.*;
public class _02_NavyBattle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        char[][] battlefield = new char[n][n];

        for (int i = 0; i < n; i++) {
            char[] currentRow = scanner.nextLine().toCharArray();
            battlefield[i] = currentRow;
        }
        int currentX = 0;
        int currentY = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (battlefield[i][j] == 'S') {
                    currentX = i;
                    currentY = j;
                    break;
                }
            }
        }
        int cruiserHealth = 3;
        int battle = 0;

        while (cruiserHealth > 0 && battle < 3) {
            String command = scanner.nextLine();
            if (command.equals("left")) {
                battlefield[currentX][currentY] = '-';
                currentY--;
                if (battlefield[currentX][currentY] == 'C') {
                    battlefield[currentX][currentY] = 'S';
                    battle++;
                } else if (battlefield[currentX][currentY] == '*') {
                    battlefield[currentX][currentY] = 'S';
                    cruiserHealth--;
                }
            } else if (command.equals("right")) {
                battlefield[currentX][currentY] = '-';
                currentY++;
                if (battlefield[currentX][currentY] == 'C') {
                    battlefield[currentX][currentY] = 'S';
                    battle++;
                } else if (battlefield[currentX][currentY] == '*') {
                    battlefield[currentX][currentY] = 'S';
                    cruiserHealth--;
                }
            } else if (command.equals("up")) {
                battlefield[currentX][currentY] = '-';
                currentX--;
                if (battlefield[currentX][currentY] == 'C') {
                    battlefield[currentX][currentY] = 'S';
                    battle++;
                } else if (battlefield[currentX][currentY] == '*') {
                    battlefield[currentX][currentY] = 'S';
                    cruiserHealth--;
                }
            } else if (command.equals("down")) {
                battlefield[currentX][currentY] = '-';
                currentX++;
                if (battlefield[currentX][currentY] == 'C') {
                    battlefield[currentX][currentY] = 'S';
                    battle++;
                } else if (battlefield[currentX][currentY] == '*') {
                    battlefield[currentX][currentY] = 'S';
                    cruiserHealth--;
                }
            }
            battlefield[currentX][currentY] = 'S';
        }
        if (battle == 3) {
            System.out.println("Mission accomplished, U-9 has destroyed all battle cruisers of the enemy!");
        } else if (cruiserHealth == 0) {
            System.out.printf("Mission failed, U-9 disappeared! Last known coordinates [%d, %d]!%n", currentX, currentY);
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(battlefield[i][j]);
            }
            System.out.println();
        }
    }
}
