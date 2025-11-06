import java.io.*;
import java.util.Scanner;

public class _04_ExtractIntegers {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\input.txt");
        FileOutputStream output = new FileOutputStream("C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\04.ExtractIntegersOutput.txt");
        Scanner scanner = new Scanner(input);
        while (scanner.hasNext()){
            if(scanner.hasNextInt()){
                output.write(scanner.nextInt());
            } else {
                scanner.next();
            }
        }
        input.close();
        output.close();
    }
}
