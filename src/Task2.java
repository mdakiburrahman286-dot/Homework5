import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {

        List<Double> temperatures = new ArrayList<>();

        // Read values from file
        try {
            File file = new File("temperatures.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextDouble()) {
                temperatures.add(scanner.nextDouble());
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        if (temperatures.isEmpty()) {
            System.out.println("No temperature data found.");
            return;
        }

        // Find maximum and minimum
        double max = temperatures.get(0);
        double min = temperatures.get(0);
        double sum = 0;

        for (double temp : temperatures) {

            if (temp > max) {
                max = temp;
            }

            if (temp < min) {
                min = temp;
            }

            sum += temp;
        }

        // Calculate average
        double average = sum / temperatures.size();

        // Display results
        System.out.println("Temperature readings: " + temperatures);
        System.out.println("Maximum temperature: " + max);
        System.out.println("Minimum temperature: " + min);
        System.out.println("Average temperature: " + average);
    }
}