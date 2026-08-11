import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShopApp {

    static Scanner input = new Scanner(System.in);
    static List<Sellable> stock = new ArrayList<>();

    public static void main(String[] args) {
        new ShopApp().run();
    }

    public void run() {

        // Step 7: Create one Product in one line
        product firstProduct = new product("Rice", -5, 10);
        firstProduct.printAllInfo();

        // Step 8: Add first Product
        stock.add(firstProduct);

        int choice;

        do {
            System.out.println("===== SHOP MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Add Service");
            System.out.println("3. Print All Stock");
            System.out.println("4. Show Total Value");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    stock.add(addProduct());
                    break;

                case 2:
                    stock.add(addService());
                    break;

                case 3:
                    printAllStock();
                    break;

                case 4:
                    showTotalValue();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    public static product addProduct() {

        System.out.print("Enter product name: ");
        String name = input.nextLine();

        System.out.print("Enter price: ");
        double price = input.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();
        input.nextLine();

        return new product(name, price, quantity);
    }

    public static Service addService() {

        System.out.print("Enter service name: ");
        String name = input.nextLine();

        System.out.print("Enter price: ");
        double price = input.nextDouble();

        System.out.print("Enter minutes: ");
        int minutes = input.nextInt();
        input.nextLine();

        return new Service(name, price, minutes);
    }

    public static void printAllStock() {

        System.out.println("===== ALL STOCK =====");

        for (Sellable item : stock) {
            item.printAllInfo();
        }
    }

    public static void showTotalValue() {

        double total = 0;

        for (Sellable item : stock) {
            total += item.getPrice();
        }

        System.out.println("Total value: " + total);
    }
}

