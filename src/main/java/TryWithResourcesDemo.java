import java.io.*;

public class TryWithResourcesDemo {
    public static void main(String[] args) {
        // The reader closes automatically when the block exits,
        // whether normally or due to an exception
        try (BufferedReader reader = new BufferedReader(new FileReader("nonexistent.txt"))) {
            String line = reader.readLine();
            System.out.println("Read: " + line);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Execution continues after the try-with-resources block");
    }
}