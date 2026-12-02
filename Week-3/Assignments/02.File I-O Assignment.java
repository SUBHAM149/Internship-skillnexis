File I/O Assignment
○ Read from a text file, count word frequency, and write output to another file.

  
import java.io.*;
import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {

        HashMap<String, Integer> frequency = new HashMap<>();

        try {
            // Read data from input file
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNext()) {
                String word = sc.next().toLowerCase();

                // Remove punctuation
                word = word.replaceAll("[^a-z0-9]", "");

                if (!word.isEmpty()) {
                    frequency.put(word, frequency.getOrDefault(word, 0) + 1);
                }
            }

            sc.close();

            // Write word frequency to output file
            FileWriter writer = new FileWriter("output.txt");

            for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
                writer.write(entry.getKey() + " : " + entry.getValue() + "\n");
            }

            writer.close();

            System.out.println("Word frequency calculated successfully.");
            System.out.println("Output written to output.txt");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}

input.txt
---------------------
Java is easy.
Java is powerful.
Java programming is fun.


output.txt
-------------------
java : 3
is : 3
easy : 1
powerful : 1
programming : 1
fun : 1
