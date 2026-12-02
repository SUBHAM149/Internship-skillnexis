
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileReadWrite {
    public static void main(String[] args) {

        try {
            // Write data to a text file
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Hello, Java!\n");
            writer.write("This is a file read and write program.");
            writer.close();

            System.out.println("Data written successfully.");

            // Read data from the text file
            FileReader reader = new FileReader("sample.txt");

            int ch;
            System.out.println("\nFile contents:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }


  Sample Output
----------------------------
Data written successfully.

File contents:
Hello, Java!
This is a file read and write program.
}
