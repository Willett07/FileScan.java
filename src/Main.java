import javax.swing.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        File selectedFile = null;

        // Check if a filename argument is provided
        if (args.length > 0) {
            selectedFile = new File(args[0]);
            if (!selectedFile.exists()) {
                System.out.println("File not found: " + args[0]);
                System.exit(1);
            }
        } else {
            // No argument, open JFileChooser
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File("src")); // or any directory you prefer
            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
            } else {
                System.out.println("File selection cancelled.");
                System.exit(0);
            }
        }

        // Now, process the selected file
        processFile(selectedFile);
    }

    public static void processFile(File file) {
        String fileName = file.getName();
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        System.out.println("Processing file: " + fileName);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Print each line
                System.out.println(line);

                // Count lines
                lineCount++;

                // Count words
                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }

                // Count characters
                charCount += line.length();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Output summary
        System.out.println("\nFile Summary:");
        System.out.println("Filename: " + fileName);
        System.out.println("Number of lines: " + lineCount);
        System.out.println("Number of words: " + wordCount);
        System.out.println("Number of characters: " + charCount);
    }
}