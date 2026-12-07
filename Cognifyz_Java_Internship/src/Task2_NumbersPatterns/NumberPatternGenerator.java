package Task2_NumbersPatterns;

import java.util.*;

public class NumberPatternGenerator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     NUMBER PATTERN GENERATOR");
        System.out.println("=================================");

        System.out.println("1. Number Triangle");
        System.out.println("2. Inverted Number Triangle");
        System.out.println("3. Number Pyramid");
        System.out.println("4. Repeated Number Pattern");

        System.out.print("\nChoose a pattern (1-4): ");

        int choice = scanner.nextInt();

        System.out.print("Enter number of rows (1-9): ");

        int rows = scanner.nextInt();

        if (rows < 1 || rows > 9) {

            System.out.println("Please enter rows between 1 and 9.");

        } else {

            System.out.println("\nYour Number Pattern:\n");

            switch (choice) {

                case 1:

                    for (int i = 1; i <= rows; i++) {

                        for (int j = 1; j <= i; j++) {
                            System.out.print(j);
                        }

                        System.out.println();
                    }

                    break;

                case 2:

                    for (int i = rows; i >= 1; i--) {

                        for (int j = 1; j <= i; j++) {
                            System.out.print(j);
                        }

                        System.out.println();
                    }

                    break;

                case 3:

                    for (int i = 1; i <= rows; i++) {

                        for (int j = 1; j <= rows - i; j++) {
                            System.out.print(" ");
                        }

                        for (int j = 1; j <= i; j++) {
                            System.out.print(j);
                        }

                        for (int j = i - 1; j >= 1; j--) {
                            System.out.print(j);
                        }

                        System.out.println();
                    }

                    break;

                case 4:

                    for (int i = 1; i <= rows; i++) {

                        for (int j = 1; j <= i; j++) {
                            System.out.print(i);
                        }

                        System.out.println();
                    }

                    break;

                default:

                    System.out.println("Invalid pattern choice!");
            }
        }

        scanner.close();
    }
}
