import java.io.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class _06_WordCount {
    public static void main(String[] args) throws IOException {
        FileInputStream firstInput = new FileInputStream("src/Resourses/words.txt");
        BufferedReader reference = new BufferedReader(new InputStreamReader(firstInput));
        FileInputStream secondInput = new FileInputStream("src/Resourses/text.txt");
        BufferedReader checkThis = new BufferedReader(new InputStreamReader(secondInput));
        FileOutputStream outputStream = new FileOutputStream("results.txt");
        PrintWriter writer = new PrintWriter(outputStream);
        String [] referenceArr = reference.readLine().split(" ");
        String [] checkTextArr = checkThis.readLine().split(" ");
        Map<String, Integer> keyAndValue = new HashMap<>();
        for (int i = 0; i < checkTextArr.length; i++) {
            for (int j = 0; j < referenceArr.length; j++) {
                if(checkTextArr[i].equals(referenceArr[j])){
                    if(!keyAndValue.keySet().contains(referenceArr[j])){
                    keyAndValue.put(referenceArr[j], 1);
                } else {
                        keyAndValue.put(referenceArr[j], keyAndValue.get(referenceArr[j]) + 1);
                    }

                }
            }
        }
        keyAndValue.entrySet().stream()
                .sorted((e1, e2) ->e2.getValue().compareTo(e1.getValue()))
                .forEach(entry -> writer.println(entry.getKey() + " - " + entry.getValue()));
        writer.flush();
    }
}
