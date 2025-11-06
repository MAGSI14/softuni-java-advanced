import java.io.*;

public class _03_ALLCAPITALS {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("src/Resourses/input.txt");
        BufferedReader reader = new BufferedReader(new InputStreamReader(input));
        FileOutputStream output = new FileOutputStream("src/Resourses/02.WriteToFileOutput.txt");
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output));
        String line = reader.readLine();
        while(line!=null){
            writer.write(line.toUpperCase());
            writer.newLine();
            line = reader.readLine();
        }
        reader.close();
        writer.flush();
    }
}
