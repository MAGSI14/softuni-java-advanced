import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class _04_CountCharacterTypes {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("src/Resourses/input.txt");
        BufferedReader reader = new BufferedReader(new InputStreamReader(input));
        FileOutputStream output = new FileOutputStream("src/Resourses/output.txt");
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output));
        Set <Character> vowels = Set.of('a', 'o', 'u', 'e', 'i');
        Set<Character> punctuation = Set.of('.', ',', '?', '!');
        int countVowels = 0;
        int countPunctuation = 0;
        int countAllOther = 0;
        String line = reader.readLine();
        while(line!=null){

            for (char currentChar:line.toCharArray()) {
                boolean containsVowels = vowels.contains(currentChar);
                boolean containsPunctuation = punctuation.contains(currentChar);
                if (currentChar != ' ') {
                    if (containsVowels) {
                        countVowels++;
                    } else if (containsPunctuation) {
                        countPunctuation++;
                    } else {
                        countAllOther++;
                    }
                }
            }
            line = reader.readLine();
        }
        writer.write("Vowels: " + countVowels);
        writer.newLine();
        writer.write("Other symbols: " + countAllOther);
        writer.newLine();
        writer.write("Punctuation: " + countPunctuation);
        writer.close();
    }
}
