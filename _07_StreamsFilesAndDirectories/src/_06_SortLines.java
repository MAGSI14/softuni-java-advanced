import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class _06_SortLines {
    public static void main(String[] args) throws IOException {
        String inputPath = "C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\input.txt";
        Path path = Paths.get(inputPath);
        List<String> lines = Files.lines(path)
                .sorted()
                .collect(Collectors.toList());
        Files.write(Paths.get("C:\\Users\\maria\\IdeaProjects\\JavaAdvanced\\_07_StreamsFilesAndDirectories\\Resourses\\06.SortLinesOutput.txt"), lines);
    }
}
