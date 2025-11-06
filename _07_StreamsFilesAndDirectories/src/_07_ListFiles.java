import java.io.File;

public class _07_ListFiles {
    public static void main(String[] args) {
        String input = "C:\\Users\\maria\\OneDrive - Министерство на образованието и науката\\Desktop\\04. Java-Advanced-Files-and-Streams-Lab-Resources\\Files-and-Streams";
        File file = new File(input);
            File[] files = file.listFiles();
        for (File nestedFile:files) {
            if(nestedFile.isFile()){
                System.out.println(nestedFile.getName() + ": [" + nestedFile.length()+ "]");
            }
        }
    }
}
