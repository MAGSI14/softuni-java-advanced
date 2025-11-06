import java.io.*;

public class _05_LineNumbers {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("src/Resourses/inputLineNumbers.txt");
        BufferedReader reader = new BufferedReader(new InputStreamReader(input));
        FileOutputStream output = new FileOutputStream("output1.txt");
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output));
            String line = reader.readLine();
            int count = 1;
            while (line!=null){
                writer.write(count + ". " + line);
                writer.newLine();
                line = reader.readLine();
                count++;
            }
            writer.close();
    }
}
