import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;
public class _01_ReadFile {
    public static void main(String[] args) {
        String fileName = "C:\\Users\\maria\\OneDrive - Министерство на образованието и науката\\Desktop\\04. Java-Advanced-Files-and-Streams-Lab-Resources\\input.txt";
        try(FileInputStream input = new FileInputStream(fileName)){
            int bytes = input.read();
            while(bytes>=0){
                System.out.print(Integer.toBinaryString(bytes) + " ");
                bytes = input.read();

            }
        }catch(IOException e){

        }
    }
}