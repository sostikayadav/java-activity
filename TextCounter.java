import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TextCounter {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      TEXT STATISTICS COUNTER         ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("\n Enter the file name: ");
        String fileName = scanner.nextLine();

        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("\n [ERROR] File not found: " + fileName);
            System.out.println(" Make sure the file is in the correct folder.");
            scanner.close();
            return;
        }

        // Counters
        int totalLines      = 0;
        int totalWords      = 0;
        int totalCharacters = 0;
        int totalLetters    = 0;
        int totalDigits     = 0;
        int totalSpaces     = 0;

        try {
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();

                // Count lines
                totalLines++;

                // Count characters (including spaces)
                totalCharacters += line.length();

                // Count words
                if (!line.trim().isEmpty()) {
                    String[] words = line.trim().split("\\s+");
                    totalWords += words.length;
                }

                // Count letters, digits, spaces
                for (char c : line.toCharArray()) {
                    if (Character.isLetter(c))     totalLetters++;
                    else if (Character.isDigit(c)) totalDigits++;
                    else if (Character.isSpace(c)) totalSpaces++;
                }
            }

            fileReader.close();

            // Display results
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║         TEXT STATISTICS              ║");
            System.out.println("║         File: " + fileName);
            System.out.println("╠══════════════════════════════════════╣");
            System.out.printf( "║  %-20s : %-15d║%n", "Total Lines",      totalLines);
            System.out.printf( "║  %-20s : %-15d║%n", "Total Words",      totalWords);
            System.out.printf( "║  %-20s : %-15d║%n", "Total Characters", totalCharacters);
            System.out.printf( "║  %-20s : %-15d║%n", "Total Letters",    totalLetters);
            System.out.printf( "║  %-20s : %-15d║%n", "Total Digits",     totalDigits);
            System.out.printf( "║  %-20s : %-15d║%n", "Total Spaces",     totalSpaces);
            System.out.println("╚══════════════════════════════════════╝");
            System.out.println("\n [SUCCESS] File analysed successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("\n [ERROR] Could not read the file.");
        }

        scanner.close();
    }
}