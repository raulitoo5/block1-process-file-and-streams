import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

public class HandleFile {

    public static Stream<String> openFile(String pathName){
        // Here I am oppening the file
        System.out.println("Directorio actual: " + System.getProperty("user.dir"));

        Stream<String> lines = null;
        Path path = Paths.get(pathName);
        try{
            lines = Files.lines(path);
        } catch (IOException e){
            e.printStackTrace();
        }
        return lines;
    }

}
