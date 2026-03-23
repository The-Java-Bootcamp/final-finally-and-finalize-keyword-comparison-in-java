import java.io.*;

public class FinallyDemo {
    static void testFinally(boolean throwError) {
        try {
            System.out.println("In try block");
            if (throwError) {
                throw new RuntimeException("Something went wrong");
            }
            System.out.println("Try block completed normally");
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally always runs\n");
        }
    }

    static void readFile(String filename) {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(filename));
            String line = reader.readLine();
            System.out.println("Read: " + line);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("Reader closed");
                } catch (IOException e) {
                    System.out.println("Error closing reader");
                }
            }
        }
    }

    public static void main(String[] args) {
        testFinally(true);
        testFinally(false);
        readFile("nonexistent.txt");
    }
}