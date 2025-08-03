import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> csvRecords = new ArrayList<>();

        boolean moreData;
        do {
            String first = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String last = SafeInput.getNonZeroLenString(in, "Enter Last Name");

            int idRaw = SafeInput.getRangedInt(in, "Enter ID Number (1–999999)", 1, 999999);
            String idFormatted = String.format("%06d", idRaw); // zero-padded 6-digit

            String email = SafeInput.getNonZeroLenString(in, "Enter Email");
            int birthYear = SafeInput.getRangedInt(in, "Enter Year of Birth", 1900, 2024);

            String record = String.format("%s, %s, %s, %s, %d", first, last, idFormatted, email, birthYear);
            csvRecords.add(record);

            moreData = SafeInput.getYNConfirm(in, "Add another record?");
        } while (moreData);

        // Save to file
        String fileName = SafeInput.getNonZeroLenString(in, "Enter filename to save (without .csv)") + ".csv";
        Path file = Paths.get("src", fileName);
        try {
            Files.write(file, csvRecords);
            System.out.println("Data saved to: " + file.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        in.close();
    }
}
