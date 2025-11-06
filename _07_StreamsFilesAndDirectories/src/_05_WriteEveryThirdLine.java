import java.io.*;

public class _05_WriteEveryThirdLine {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\input.txt");
        BufferedReader reader = new BufferedReader(new InputStreamReader(input));
        FileOutputStream output = new FileOutputStream("C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\05.WriteEveryThirdLineOutput.txt");
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output));
        String line = reader.readLine();
        int count = 1;
        while(line != null){
            if(count%3==0){
                writer.write(line);
                writer.newLine();
            }
            line = reader.readLine();
            count++;
        }
        reader.close();
        writer.flush();
        writer.flush();
    }
}
