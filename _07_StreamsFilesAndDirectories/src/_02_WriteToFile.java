import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;
public class _02_WriteToFile {
    public static void main(String[] args) throws IOException {
        String fileName = "C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\input.txt";
        FileInputStream input = new FileInputStream(fileName);
        int oneByte = input.read();
        Set <Character> punctuation = Set.of('.',',','!','?');
        FileOutputStream output = new FileOutputStream("C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\02.WriteToFileOutput.txt");
        while(oneByte>=0){
            char symbol = (char) oneByte;
            boolean contains = punctuation.contains(symbol);
            if(!contains){
                output.write(symbol);
            }
            oneByte = input.read();
        }
    }
}
