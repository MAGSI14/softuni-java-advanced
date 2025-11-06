import javax.imageio.metadata.IIOMetadataFormatImpl;
import java.util.*;
public class _06_StringMatrixRotation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String read = scanner.nextLine();
        String[] command = read.split("\\(");
        String[] degrees = command[1].split("\\)");
        List<String> list = new ArrayList<>();
        String input = scanner.nextLine();
        while (!input.equals("END")) {
            list.add(input);
            input = scanner.nextLine();
        }
        int maxLength = Integer.MIN_VALUE;
        for (int i = 0; i < list.size() - 1; i++) {
            char [] size1 = list.get(i).toCharArray();
            if(size1.length > maxLength){
                maxLength = size1.length;
            }
        }
        char[][] matrix = new char[list.size()][];
        for (int i = 0; i < list.size(); i++) {
            int leftover = maxLength - list.get(i).length();
            for (int j = 0; j < list.size(); j++) {
                String whole = "";
                whole = list.get(i);
                if (list.get(i).length() < maxLength) {
                    for (int k = 0; k < leftover; k++) {
                         whole+= " ";
                    }
                }
                matrix[i] = whole.toCharArray();
            }
        }
            int rr = Integer.parseInt(degrees[0]) / 90;
        if(rr>9 && rr%10==0){
            rr/=10;
        }
            while (rr > 3) {
                rr -= 4;
            }
            if (rr==0){
                for (int i = 0; i < matrix.length; i++) {
                    System.out.println(matrix[i]);
                }
            } else if (rr == 1) {
                for (int i = 0; i < matrix[0].length; i++) {
                    for (int j = matrix.length - 1; j > -1; j--) {
                        System.out.print(matrix[j][i]);
                    }
                    System.out.println();
                }
            } else if (rr == 2) {
                for (int i = matrix.length - 1; i > -1; i--) {
                    for (int j = matrix[0].length - 1; j > -1; j--) {
                        System.out.print(matrix[i][j]);
                    }
                    System.out.println();
                }
            } else if (rr == 3) {
                for (int i = matrix[0].length - 1; i > - 1 ; i--) {
                    for (int j = 0; j < matrix.length; j++) {
                        System.out.print(matrix[j][i]);
                    }
                    System.out.println();
                }
            }
        }
    }

