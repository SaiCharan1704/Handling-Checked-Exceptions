package Week3;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class HandlingCheckedExceptions {

    public static void readFileContent(String filePath) {
        System.out.println("Attempting to read file from: " + filePath);
        
        // Try-with-resources automatically closes the reader resource when complete
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            System.out.println("\n--- File Content Start ---");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("--- File Content End ---\n");
            
        } catch (FileNotFoundException e) {
            // Specific exception: File does not exist at path
            System.err.println("Error: The specified file could not be found.");
            System.err.println("Details: " + e.getMessage());
            
        } catch (IOException e) {
            // General exception: Issue occurred while actively reading data
            System.err.println("Error: A general I/O error occurred while reading the file.");
            System.err.println("Details: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // 1. Test with a file path that likely does not exist to demonstrate catch block
        String missingFilePath = "non_existent_data_file.txt";
        readFileContent(missingFilePath);
        
        // 2. Test with a real path if you create one locally
        // String validFilePath = "sample.txt";
        // readFileContent(validFilePath);
    }
}