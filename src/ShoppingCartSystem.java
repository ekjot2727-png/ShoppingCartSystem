import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShoppingCartSystem {
    private static List<Product> productCatalog;
    private static ShoppingCart cart;
    private static Scanner scanner;

    public static void main(String[] args) {
        initializeProducts();
        cart = new ShoppingCart();
        scanner = new Scanner(System.in);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("       WELCOME TO THE SHOPPING CART SYSTEM");
        System.out.println("=".repeat(60) + "\n");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    showProductList();
                    break;
                case 2:
                    addItemToCart();
                    break;
                case 3:
                    removeItemFromCart();
                    break;
                case 4:
                    cart.viewCart();
                    break;
                case 5:
                    updateCartItemQuantity();
                    break;
                case 6:
                    calculateTotalBill();
                    break;
                case 7:
                    clearCart();
                    break;
                case 8:
                    running = false;
                    System.out.println("\nThank you for shopping with us! Goodbye!\n");
                    break;
                default:
                    System.out.println("Invalid choice! Please select a valid option (1-8).\n");
            }
        }

        scanner.close();
    }

    private static void initializeProducts() {
        productCatalog = new ArrayList<>();
        productCatalog.add(new Product(101, "Laptop", 899.99, "High-performance laptop"));
        productCatalog.add(new Product(102, "Smartphone", 599.99, "Latest model smartphone"));
        productCatalog.add(new Product(103, "Headphones", 79.99, "Wireless noise-cancelling"));
        productCatalog.add(new Product(104, "Keyboard", 49.99, "Mechanical gaming keyboard"));
        productCatalog.add(new Product(105, "Mouse", 29.99, "Ergonomic wireless mouse"));
        productCatalog.add(new Product(106, "Monitor", 299.99, "27-inch 4K monitor"));
        productCatalog.add(new Product(107, "Webcam", 89.99, "HD 1080p webcam"));
        productCatalog.add(new Product(108, "USB Cable", 9.99, "USB-C charging cable"));
        productCatalog.add(new Product(109, "Tablet", 399.99, "10-inch tablet"));
        productCatalog.add(new Product(110, "Charger", 24.99, "Fast charging adapter"));
    }

    private static void displayMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("MENU OPTIONS:");
        System.out.println("-".repeat(60));
        System.out.println("1. Show Product List");
        System.out.println("2. Add Item to Cart");
        System.out.println("3. Remove Item from Cart");
        System.out.println("4. View Cart");
        System.out.println("5. Update Cart Item Quantity");
        System.out.println("6. Calculate Total Bill");
        System.out.println("7. Clear Cart");
        System.out.println("8. Exit");
        System.out.println("-".repeat(60));
    }

    private static void showProductList() {
        System.out.println("\n" + "=".repeat(85));
        System.out.println("AVAILABLE PRODUCTS");
        System.out.println("=".repeat(85));
        
        for (Product product : productCatalog) {
            System.out.println(product);
        }
        
        System.out.println("=".repeat(85) + "\n");
    }

    private static void addItemToCart() {
        showProductList();
        
        int productId = getIntInput("Enter Product ID to add: ");
        Product product = findProductById(productId);
        
        if (product == null) {
            System.out.println("Error: Product with ID " + productId + " not found!\n");
            return;
        }
        
        int quantity = getIntInput("Enter quantity: ");
        cart.addItem(product, quantity);
        System.out.println();
    }

    private static void removeItemFromCart() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty! Nothing to remove.\n");
            return;
        }
        
        cart.viewCart();
        int productId = getIntInput("Enter Product ID to remove: ");
        cart.removeItem(productId);
        System.out.println();
    }

    private static void updateCartItemQuantity() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty! Nothing to update.\n");
            return;
        }
        
        cart.viewCart();
        int productId = getIntInput("Enter Product ID to update: ");
        int newQuantity = getIntInput("Enter new quantity: ");
        cart.updateQuantity(productId, newQuantity);
        System.out.println();
    }

    private static void calculateTotalBill() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty! Total: $0.00\n");
            return;
        }
        
        System.out.println("\n" + "=".repeat(85));
        System.out.println("BILL SUMMARY");
        System.out.println("=".repeat(85));
        
        for (CartItem item : cart.getItems()) {
            System.out.println(item);
        }
        
        System.out.println("=".repeat(85));
        System.out.printf("TOTAL BILL: $%.2f\n", cart.calculateTotal());
        System.out.println("=".repeat(85) + "\n");
    }

    private static void clearCart() {
        cart.clearCart();
        System.out.println();
    }

    private static Product findProductById(int id) {
        for (Product product : productCatalog) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine();
        return input;
    }
}
