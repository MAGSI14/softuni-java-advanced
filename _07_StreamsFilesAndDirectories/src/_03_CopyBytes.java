import java.io.*;
public class _03_CopyBytes {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\input.txt");
        PrintWriter printer = new PrintWriter("C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\03.CopyBytesOutput.txt");
        int oneByte = input.read();
        while(oneByte>=0) {
            if (oneByte == ' ' || oneByte == '\n') {
                printer.print((char) oneByte);
            } else{
                printer.print(oneByte);
            }
            oneByte = input.read();
        }
    }
}
