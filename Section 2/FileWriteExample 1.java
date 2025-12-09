package session2;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriteExample {
    public static void main(String[] args) {

        try {
            // Create a FileWriter for the output file
            FileWriter writer = new FileWriter("assignment_output.txt");

            // Write a simple sentence to the file
            writer.write("This is a test.");

            // Close the writer to save the file
            writer.close();

            System.out.println("Successfully wrote to assignment_output.txt");

        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }
}
