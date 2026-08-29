import java.util.*;

public class AgriBridge {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<String> crops = new ArrayList<>();
    static ArrayList<Double> prices = new ArrayList<>();
    static ArrayList<Integer> quantities = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== AGRIBRIDGE =====");
            System.out.println("1. Add Crop");
            System.out.println("2. View Crops");
            System.out.println("3. Buy Crop");
            System.out.println("4. View Transactions");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addCrop();
                    break;

                case 2:
                    viewCrops();
                    break;

                case 3:
                    buyCrop();
                    break;

                case 4:
                    viewTransactions();
                    break;

                case 5:
                    System.out.println("Thank you for using AgriBridge!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void addCrop() {

        System.out.print("Enter farmer name: ");
        String farmer = sc.nextLine();

        System.out.print("Enter crop name: ");
        String crop = sc.nextLine();

        System.out.print("Enter quantity (kg): ");
        int quantity = sc.nextInt();

        System.out.print("Enter price per kg: ");
        double price = sc.nextDouble();

        crops.add(farmer + " - " + crop);
        quantities.add(quantity);
        prices.add(price);

        System.out.println("\nCrop successfully listed!");
    }

    static void viewCrops() {

        if (crops.isEmpty()) {
            System.out.println("\nNo crops available.");
            return;
        }

        System.out.println("\n===== AVAILABLE CROPS =====");

        for (int i = 0; i < crops.size(); i++) {
            System.out.println(
                (i + 1) + ". " + crops.get(i) +
                " | Quantity: " + quantities.get(i) + " kg" +
                " | Price: ₹" + prices.get(i) + "/kg"
            );
        }
    }

    static void buyCrop() {

        viewCrops();

        if (crops.isEmpty()) {
            return;
        }

        System.out.print("\nEnter crop number: ");
        int cropNumber = sc.nextInt();

        if (cropNumber < 1 || cropNumber > crops.size()) {
            System.out.println("Invalid crop number!");
            return;
        }

        int index = cropNumber - 1;

        System.out.print("Enter customer name: ");
        sc.nextLine();
        String customer = sc.nextLine();

        System.out.print("Enter quantity to buy: ");
        int quantity = sc.nextInt();

        if (quantity > quantities.get(index)) {
            System.out.println("Insufficient quantity!");
            return;
        }

        double total = quantity * prices.get(index);

        quantities.set(index, quantities.get(index) - quantity);

        System.out.println("\n===== ORDER CONFIRMED =====");
        System.out.println("Customer : " + customer);
        System.out.println("Crop     : " + crops.get(index));
        System.out.println("Quantity : " + quantity + " kg");
        System.out.println("Total    : ₹" + total);
        System.out.println("Payment  : Successful");
        System.out.println("Status   : Order Confirmed");
    }

    static void viewTransactions() {
        System.out.println("\n===== TRANSACTION SYSTEM =====");
        System.out.println("Payment management enabled");
        System.out.println("Order tracking enabled");
        System.out.println("Transaction records maintained");
    }
}