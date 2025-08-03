import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.*;

public class FileScan {

    public static void main(String[] args) {
        Path filePath = null;

        if (args.length > 0) {
            // 🟨 Force all paths to be inside scanApp folder
            filePath = Paths.get("scanApp", args[0]);

            if (!Files.exists(filePath)) {
                System.out.println("File not found: " + filePath.toAbsolutePath());
                return;
            }
        } else {
            // 🟦 Fallback to JFileChooser (for GUI use)
            JFileChooser chooser = new JFileChooser("scanApp");
            chooser.setDialogTitle("Choose a file to scan");

            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                filePath = chooser.getSelectedFile().toPath();
            } else {
                System.out.println("No file selected. Exiting.");
                return;
            }
        }

        // 🧾 Read and scan the file
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        System.out.println("\n--- Scanning File: " + filePath.getFileName() + " ---");

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                if (!line.trim().isEmpty()) {
                    wordCount += line.trim().split("\\s+").length;
                }
                charCount += line.length();
            }

            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
