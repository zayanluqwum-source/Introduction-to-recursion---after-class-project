import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a whole number.");
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        scanner.close();

        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
            return;
        }

        printZigzag(1, n);
    }

    private static void printZigzag(int current, int max) {
        if (current > max) {
            return;
        }

        printIndentedLine(current);
        printZigzag(current + 1, max);

        if (current < max) {
            printIndentedLine(current);
        }
    }

    private static void printIndentedLine(int value) {
        for (int i = 0; i < value - 1; i++) {
            System.out.print(" ");
        }
        System.out.println(value);
    }
}
