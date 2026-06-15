import java.util.Scanner;

public class Eggs {

    static final double PRICE_PER_DOZEN = 3.25;
    static final double PRICE_PER_LOOSE_EGG = 0.45;

    public static int calculateDozens(int eggs) {
        return eggs / 12;
    }

    public static int calculateLooseEggs(int eggs) {
        return eggs % 12;
    }

    public static double calculateTotalCost(int dozens, int looseEggs) {
        return (dozens * PRICE_PER_DOZEN) + (looseEggs * PRICE_PER_LOOSE_EGG);
    }

    public static String buildExplanation(int eggs, int dozens, int looseEggs, double total) {
        return String.format(
                "You ordered %d eggs. That's %d dozen at $%.2f per dozen and %d loose eggs at $%.2f each for a total of $%.2f.",
                eggs, dozens, PRICE_PER_DOZEN, looseEggs, PRICE_PER_LOOSE_EGG, total
        );
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of eggs in the order: ");
        int eggs = input.nextInt();

        if (eggs < 0) {
            System.out.println("Error: Number of eggs cannot be negative.");
            input.close();
            return;
        }

        int dozens = calculateDozens(eggs);
        int looseEggs = calculateLooseEggs(eggs);
        double totalCost = calculateTotalCost(dozens, looseEggs);
        String explanation = buildExplanation(eggs, dozens, looseEggs, totalCost);

        System.out.println(explanation);

        input.close();
    }
}