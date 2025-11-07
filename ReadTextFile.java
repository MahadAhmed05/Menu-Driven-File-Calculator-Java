
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ReadTextFile {

    public static void main(String[] args) {
        String filePath = "E:\\University\\Semester 2\\OOPS\\Practice Question of File Reading\\Data.txt";

        // Example: Group by column 1 (Region)
        calculateGroupTotal(3, filePath);
    }

    public static void calculateGroupTotal(int columnNo, String filePath) {
        File myFile = new File(filePath);
        Map<String, Double> totals = new HashMap<>();

        try (Scanner fileToRead = new Scanner(myFile)) {
            if (fileToRead.hasNextLine()) {
                fileToRead.nextLine();
            }

            while (fileToRead.hasNextLine()) {
                String line = fileToRead.nextLine();

                // Split the line by tab
                String[] parts = line.split("\t");

                // Skip invalid lines
                if (parts.length < 6) {
                    continue;
                }

                // Get group key (e.g., Region, Product, etc.)
                String key = parts[columnNo].trim();

                // Parse quantity and unit price
                int qty = Integer.parseInt(parts[4].trim());
                int price = Integer.parseInt(parts[5].trim());

                // Calculate total sale
                double total = qty * price;

                // Add to map (sum by group)
                totals.put(key, totals.getOrDefault(key, 0.0) + total);
            }

            // Print final totals
            System.out.println("=== Group Totals by Column " + columnNo + " ===");
            for (Map.Entry<String, Double> entry : totals.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format in file.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
