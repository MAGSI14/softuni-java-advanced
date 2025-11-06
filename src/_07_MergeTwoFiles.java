import java.io.*;

public class _07_MergeTwoFiles {
    public static void main(String[] args) throws IOException {
        FileInputStream inputOne = new FileInputStream("src/Resourses/inputOne.txt");
        FileInputStream inputTwo = new FileInputStream("src/Resourses/inputTwo.txt");
        BufferedReader readerOne = new BufferedReader(new InputStreamReader(inputOne));
        BufferedReader readerTwo = new BufferedReader(new InputStreamReader(inputTwo));
        String lineOne = readerOne.readLine();
        String lineTwo = readerTwo.readLine();
        PrintWriter writer = new PrintWriter("outputForSeventh.txt");
        while(lineOne!=null){
            writer.println(lineOne);
            lineOne = readerOne.readLine();
        }
        while(lineTwo!=null){
            writer.println(lineTwo);
            lineTwo = readerTwo.readLine();
        }
        writer.close();
    }
}
