import java.util.Scanner;

public class memberLevel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter membership level (Silver, Gold, Platinum): ");
        String level = sc.nextLine();

        System.out.print("Enter total purchase amount: ");
        double totalPurchase = sc.nextDouble();

        double discountRate;

        switch (level.toLowerCase()) {
            case "silver":
                discountRate = 0.05;
                break;
            case "gold":
                discountRate = 0.10;
                break;
            case "platinum":
                discountRate = 0.15;
                break;
            default:
                discountRate = 0.00;
        }

        double discount = totalPurchase * discountRate;
        double finalPrice = totalPurchase - discount;

        System.out.println("\n--- Receipt ---");
        System.out.println("Member level: " + level);
        System.out.printf("Total purchase: %.2f\n", totalPurchase);
        System.out.printf("Discount: %.2f\n", discount);
        System.out.printf("Final price: %.2f\n", finalPrice);

        sc.close();
    }
}
