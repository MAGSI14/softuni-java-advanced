import java.io.*;

public class _08_GetFolderSize {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\maria\\OneDrive - Министерство на образованието и науката\\Desktop\\04. Java-Advanced-Files-and-Streams-Exercises-Resources\\Exercises Resources");
        if(file.isDirectory()){
            System.out.println("Folder size: " + file.length());
        }
    }
}
