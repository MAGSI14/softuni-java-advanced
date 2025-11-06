import java.util.Arrays;
import java.util.*;
public class _02_TreasureHunt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] dimensions = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
        String[][] map = new String[dimensions[0]][dimensions[1]];
        for (int i = 0; i < dimensions[0]; i++) {
            String [] line = scanner.nextLine().split(" ");
            map[i] = line;
        }
        int currentX = 0;
        int currentY = 0;
        for (int i = 0; i < dimensions[0]; i++) {
            for (int j = 0; j < dimensions[1]; j++) {
                if(map[i][j].equals("Y")){
                    currentX = i;
                    currentY = j;
                }
            }
        }
        List <String> directions = new ArrayList<>();
        String command = scanner.nextLine();
        while (!command.equals("Finish")){
            if(command.equals("up")){
                if(currentX>0) {
                    currentX --;
                    if (map[currentX][currentY].equals("T")) {
                        currentX ++;
                    } else {
                        directions.add(command);
                    }
                }
            } else if (command.equals("down")) {
                if(currentX < dimensions[0] - 1) {
                    currentX ++;
                    if (map[currentX][currentY].equals("T")) {
                        currentX --;
                    } else {
                        directions.add(command);
                    }
                }
            }else if(command.equals("left")){
                if(currentY>0) {
                    currentY --;
                    if (map[currentX][currentY].equals("T")) {
                        currentY ++;
                    } else {
                        directions.add(command);
                    }
                }
            }else if(command.equals("right")){
                if(currentY<dimensions[1] - 1) {
                    currentY ++;
                    if (map[currentX][currentY].equals("T")) {
                        currentY --;
                    } else {
                        directions.add(command);
                    }
                }
            }
            if(map[currentX][currentY].equals("X")){
                break;
            }
            command = scanner.nextLine();
        }
        if(map[currentX][currentY].equals("X")){
            System.out.println("I've found the treasure!");
            System.out.printf("The right path is " + String.join(", ", directions));
        } else{
            System.out.println("The map is fake!");
        }
    }
}
