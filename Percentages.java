import java.util.Scanner;

public class Percentages {

    public static void computePercent(double first, double second) {
        if (second == 0) {
            System.out.println("Cannot compute: division by zero (second value is 0).");
            return;
        }
        double percent = (first / second) * 100;
        System.out.printf("%.1f is %.1f percent of %.1f%n", first, percent, second);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        computePercent(first, second);
        computePercent(second, first);

        input.close();
    }
}