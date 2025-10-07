import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadingFiles {
    public static void main(String[] args) {

        BufferedReader bufReader = null;
        try {
            FileReader fileReader = new FileReader("src/main/resources/poem.txt");
            bufReader = new BufferedReader(fileReader);

            String input;
            while ((input = bufReader.readLine()) != null) {
                System.out.println(input);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Something has gone terribly wrong: " + e);
        } catch (IOException ioe) {
            System.out.println("Weird io problem: " + ioe);
        }
    }
}
