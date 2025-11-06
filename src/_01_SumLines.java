import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class _01_SumLines {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("src/Resourses/input.txt");
        BufferedReader reader = new BufferedReader(new InputStreamReader(input));
        String line = reader.readLine();
        while(line!=null){
            long sum = 0;
            for (char currentLine:line.toCharArray()) {
                sum+=currentLine;
            }
            System.out.println(sum);
            line = reader.readLine();
        }
    }
}