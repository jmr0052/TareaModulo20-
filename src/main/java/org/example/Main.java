/**
 * Unit Converter - AI-Assisted Project
 * This program converts between different units of measurement.
 * Logic drafted with AI assistance (Claude by Anthropic).
 */

import java.util.Scanner;

public class Main {

    // --- LENGTH CONVERSIONS ---
    public static double kmToMiles(double km) {
        return km * 0.621371;
    }

    public static double milesToKm(double miles) {
        return miles * 1.60934;
    }

    // --- TEMPERATURE CONVERSIONS ---
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    // --- WEIGHT CONVERSIONS ---
    public static double kgToPounds(double kg) {
        return kg * 2.20462;
    }

    public static double poundsToKg(double pounds) {
        return pounds / 2.20462;
    }

    // --- SPEED CONVERSIONS (feature-update) ---
    public static double kmhToMph(double kmh) {
        return kmh * 0.621371;
    }

    public static double mphToKmh(double mph) {
        return mph * 1.60934;
    }

    // --- MAIN MENU ---
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== UNIT CONVERTER ===");

        while (running) {
            System.out.println("\nChoose a conversion:");
            System.out.println("1. Kilometers to Miles");
            System.out.println("2. Miles to Kilometers");
            System.out.println("3. Celsius to Fahrenheit");
            System.out.println("4. Fahrenheit to Celsius");
            System.out.println("5. Kilograms to Pounds");
            System.out.println("6. Pounds to Kilograms");
            System.out.println("7. km/h to mph");
            System.out.println("8. mph to km/h");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            int choice = scanner.nextInt();

            if (choice == 0) {
                running = false;
                System.out.println("Goodbye!");
                continue;
            }

            System.out.print("Enter value: ");
            double value = scanner.nextDouble();
            double result;

            switch (choice) {
                case 1:
                    result = kmToMiles(value);
                    System.out.printf("%.2f km = %.2f miles%n", value, result);
                    break;
                case 2:
                    result = milesToKm(value);
                    System.out.printf("%.2f miles = %.2f km%n", value, result);
                    break;
                case 3:
                    result = celsiusToFahrenheit(value);
                    System.out.printf("%.2f C = %.2f F%n", value, result);
                    break;
                case 4:
                    result = fahrenheitToCelsius(value);
                    System.out.printf("%.2f F = %.2f C%n", value, result);
                    break;
                case 5:
                    result = kgToPounds(value);
                    System.out.printf("%.2f kg = %.2f pounds%n", value, result);
                    break;
                case 6:
                    result = poundsToKg(value);
                    System.out.printf("%.2f pounds = %.2f kg%n", value, result);
                    break;
                case 7:
                    result = kmhToMph(value);
                    System.out.printf("%.2f km/h = %.2f mph%n", value, result);
                    break;
                case 8:
                    result = mphToKmh(value);
                    System.out.printf("%.2f mph = %.2f km/h%n", value, result);
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}