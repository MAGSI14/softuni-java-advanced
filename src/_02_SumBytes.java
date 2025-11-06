import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class _02_SumBytes {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("src/Resourses/input.txt");
        BufferedReader reader = new BufferedReader(new InputStreamReader(input));
        String line = reader.readLine();
        long sum = 0;
        while(line!=null){
            for (char currentChar:line.toCharArray()) {
                sum+=currentChar;
            }
            line = reader.readLine();
        }
        System.out.println(sum);
    }
}
