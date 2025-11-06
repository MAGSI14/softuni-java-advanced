import java.util.*;
public class _02_StickyFingers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int fieldSize = Integer.parseInt(scanner.nextLine());
        String [] commands = scanner.nextLine().split(",");
        String [][] matrix = new String[fieldSize][fieldSize];
        for (int i = 0; i < fieldSize; i++) {
            String [] CurrentRow = scanner.nextLine().split(" ");
            matrix[i] = CurrentRow;
        }
        int currentX = 0;
        int currentY = 0;
        for (int i = 0; i < fieldSize; i++) {
            for (int j = 0; j < fieldSize; j++) {
                if(matrix[i][j].equals("D")){
                    currentX = i;
                    currentY = j;
                    break;
                }
            }
        }
        int stolenMoney = 0;
        boolean flag = false;
        for (int i = 0; i < commands.length; i++) {
            if(commands[i].equals("up")){
                if(currentX>0) {
                    matrix[currentX][currentY] = "+";
                    currentX--;
                }else {
                    System.out.println("You cannot leave the town, there is police outside!");
                }
                if(matrix[currentX][currentY].equals("$")){
                    stolenMoney +=currentX*currentY;
                    matrix[currentX][currentY] = "D";
                    System.out.printf("You successfully stole %d$.%n", currentX*currentY);
                } else if(matrix[currentX][currentY].equals("P")){
                    System.out.printf("You got caught with %d$, and you are going to jail.%n",stolenMoney);
                    matrix[currentX][currentY] = "#";
                    flag = true;
                    break;
                }
            } else if (commands[i].equals("down")){
                if(currentX<matrix[0].length - 1) {
                    matrix[currentX][currentY] = "+";
                    currentX++;
                } else {
                    System.out.println("You cannot leave the town, there is police outside!");
                }
                if(matrix[currentX][currentY].equals("$")){
                    stolenMoney +=currentX*currentY;
                    matrix[currentX][currentY] = "D";
                    System.out.printf("You successfully stole %d$.%n", currentX*currentY);
                } else if(matrix[currentX][currentY].equals("P")){
                    System.out.printf("You got caught with %d$, and you are going to jail.%n",stolenMoney);
                    matrix[currentX][currentY] = "#";
                    flag = true;
                    break;
                }
            } else if(commands[i].equals("left")){
                if(currentY>0) {
                    matrix[currentX][currentY] = "+";
                    currentY--;
                } else {
                    System.out.println("You cannot leave the town, there is police outside!");
                }
                if(matrix[currentX][currentY].equals("$")){
                    stolenMoney +=currentX*currentY;
                    matrix[currentX][currentY] = "D";
                    System.out.printf("You successfully stole %d$.%n", currentX*currentY);
                } else if(matrix[currentX][currentY].equals("P")){
                    System.out.printf("You got caught with %d$, and you are going to jail.%n",stolenMoney);
                    matrix[currentX][currentY] = "#";
                    flag = true;
                    break;
                }
            } else if(commands[i].equals("right")){
                if(currentY< matrix[1].length - 1) {
                    matrix[currentX][currentY] = "+";
                    currentY++;
                } else {
                    System.out.println("You cannot leave the town, there is police outside!");
                }
                if(matrix[currentX][currentY].equals("$")){
                    stolenMoney +=currentX*currentY;
                    matrix[currentX][currentY] = "D";
                    System.out.printf("You successfully stole %d$.%n", currentX*currentY);
                } else if(matrix[currentX][currentY].equals("P")){
                    System.out.printf("You got caught with %d$, and you are going to jail.%n",stolenMoney);
                    matrix[currentX][currentY] = "#";
                    flag = true;
                    break;
                }
            }
            matrix[currentX][currentY] = "D";
        }
        if(!flag){
            System.out.printf("Your last theft has finished successfully with %d$ in your pocket.%n", stolenMoney);
        }
        for (int i = 0; i < fieldSize; i++) {
            System.out.println(String.join(" ", matrix[i]));
        }
    }
}
