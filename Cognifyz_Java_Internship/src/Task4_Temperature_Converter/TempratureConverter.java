package Task4_Temperature_Converter;
import java.util.Scanner;
public class TempratureConverter {

    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            System.out.println("===== TEMPERATURE CONVERTER =====");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");

            System.out.print("Choose conversion direction (1 or 2): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter 1 or 2.");
                scanner.close();
                return;
            }

            int choice = scanner.nextInt();

            if (choice != 1 && choice != 2) {
                System.out.println("Invalid choice! Please select 1 or 2.");
                scanner.close();
                return;
            }

            System.out.print("Enter temperature: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid temperature! Please enter a number.");
                scanner.close();
                return;
            }

            double temperature = scanner.nextDouble();
            double result;

            if (choice == 1) {
                result = (temperature * 9 / 5) + 32;

                System.out.printf(
                        "%.2f Celsius = %.2f Fahrenheit%n",
                        temperature, result
                );

            } else {
                result = (temperature - 32) * 5 / 9;

                System.out.printf(
                        "%.2f Fahrenheit = %.2f Celsius%n",
                        temperature, result
                );
            }

            scanner.close();
        }



}
