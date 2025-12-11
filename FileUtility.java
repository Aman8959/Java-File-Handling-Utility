import java.io.*;
import java.util.Scanner;

public class FileUtility {

    // Write text to a file
    public static void writeToFile(String fileName, String content) {
        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write(content);
            writer.close();
            System.out.println("✔ File written successfully!\n");
        } catch (IOException e) {
            System.out.println("Error while writing to file: " + e.getMessage());
        }
    }

    //  Read text from a file
    public static void readFromFile(String fileName) {
        try {
            File file = new File(fileName);
            Scanner reader = new Scanner(file);
            System.out.println("📄 FILE CONTENT:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }

    //  Append new text to a file
    public static void appendToFile(String fileName, String newContent) {
        try {
            FileWriter writer = new FileWriter(fileName, true);
            writer.write("\n" + newContent);
            writer.close();
            System.out.println("✔ Content appended successfully!\n");
        } catch (IOException e) {
            System.out.println("Error while appending to file: " + e.getMessage());
        }
    }

    // Main program for demonstration
    public static void main(String[] args) {

        String fileName = "sample.txt";

        writeToFile(fileName, "This is the original text inside the file.");

        readFromFile(fileName);

        appendToFile(fileName, "This line is added later as modification.");

        readFromFile(fileName);
    }
}
