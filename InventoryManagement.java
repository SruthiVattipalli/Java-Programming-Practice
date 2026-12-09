import java.util.*;

public class InventoryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> inventory = new HashMap<>();

        while (true) {
            System.out.println("\n--- Inventory Management ---");
            System.out.println("1.Add Product");
            System.out.println("2.Update Stock");
            System.out.println("3.View Inventory");
            System.out.println("4.Search Product");
            System.out.println("5.Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();

                    if (quantity < 0) {
                        System.out.println("Invalid quantity.");
                        break;
                    }

                    inventory.put(name,
                        inventory.getOrDefault(name, 0) + quantity);

                    System.out.println("Product added.");
                    break;

                case 2:
                    System.out.print("Product Name: ");
                    name = sc.nextLine();

                    if (inventory.containsKey(name)) {
                        System.out.print("New Quantity: ");
                        quantity = sc.nextInt();

                        if (quantity < 0) {
                            System.out.println("Invalid quantity.");
                        } else {
                            inventory.put(name, quantity);
                            System.out.println("Stock updated.");
                        }
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    System.out.println("\nCurrent Inventory:");

                    for (Map.Entry<String, Integer> entry :
                            inventory.entrySet()) {
                        System.out.println(
                            entry.getKey() + " : " + entry.getValue());
                    }
                    break;

                case 4:
                    System.out.print("Enter product name: ");
                    name = sc.nextLine();

                    if (inventory.containsKey(name)) {
                        System.out.println("Available Stock: " +
                            inventory.get(name));
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 5:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
