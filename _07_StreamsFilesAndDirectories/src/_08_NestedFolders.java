import java.io.File;

public class _08_NestedFolders {
    public static void main(String[] args) {
        String path = "C:\\Users\\maria\\OneDrive - Министерство на образованието и науката\\Desktop\\04. Java-Advanced-Files-and-Streams-Lab-Resources\\Files-and-Streams";
        File file = new File(path);
        File[]files = file.listFiles();
        for (File nestedFile:files) {
            if(nestedFile.isDirectory()){
                System.out.println(nestedFile);
            }
        }
    }
}
