
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] products = {"Laptop", "Mobile", "Headphones", "Keyboard", "Mouse"};
        double[] prices = {50000, 15000, 1500, 800, 500};

        int[] quantity = new int[5];
        int choice;
        double total = 0;

        System.out.println("================================");
        System.out.println("   ONLINE SHOPPING BILLING SYSTEM");
        System.out.println("================================");

        do {
            System.out.println("\nAvailable Products:");
            System.out.println("1. Laptop       - Rs.50000");
            System.out.println("2. Mobile       - Rs.15000");
            System.out.println("3. Headphones   - Rs.1500");
            System.out.println("4. Keyboard     - Rs.800");
            System.out.println("5. Mouse        - Rs.500");
            System.out.println("6. Generate Bill");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 5) {
                System.out.print("Enter quantity: ");
                int q = sc.nextInt();

                if (q > 0) {
                    quantity[choice - 1] += q;
                    System.out.println("Product added to cart!");
                } else {
                    System.out.println("Invalid quantity!");
                }
            }
            else if (choice == 6) {
                total = 0;

                System.out.println("\n========== CUSTOMER BILL ==========");
                System.out.println("Product\t\tQty\tPrice");

                for (int i = 0; i < 5; i++) {
                    if (quantity[i] > 0) {
                        double amount = quantity[i] * prices[i];
                        total += amount;

                        System.out.println(products[i] + "\t"
                                + quantity[i] + "\tRs." + amount);
                    }
                }

                double discount = total * 0.05;
                double finalAmount = total - discount;

                System.out.println("-----------------------------------");
                System.out.println("Total Amount : Rs." + total);
                System.out.println("Discount (5%): Rs." + discount);
                System.out.println("Final Amount : Rs." + finalAmount);
                System.out.println("===================================");
                System.out.println("Thank you for shopping!");

            }
            else if (choice == 7) {
                System.out.println("Thank you! Visit Again.");
            }
            else {
                System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
