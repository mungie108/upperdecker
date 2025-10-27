import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        String filePath = "sample.txt";

        try {

            //reads file based on file path
            String content = Files.readString(Paths.get(filePath));

            //replaces file content spaces with no space
            String noSpaces = content.replace(" ", "");

            //outputs it to console
            System.out.println(noSpaces);

            //writes the new string out to path as new file
            Files.writeString(Paths.get("noSpaces2.txt"), noSpaces);

        }
        catch (IOException Exception){
            Exception.printStackTrace();
        }
        }
    }
