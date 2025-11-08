import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Error: Quantity must be greater than 0");
            return;
        }

        for (CartItem item : items) {
            if (item.getProduct().getId() == product.getId()) {
                item.addQuantity(quantity);
                System.out.println("Updated quantity for " + product.getName() + 
                    ". New quantity: " + item.getQuantity());
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        System.out.println(product.getName() + " added to cart (Quantity: " + quantity + ")");
    }

    public void removeItem(int productId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProduct().getId() == productId) {
                String productName = items.get(i).getProduct().getName();
                items.remove(i);
                System.out.println(productName + " removed from cart");
                return;
            }
        }
        System.out.println("Error: Product not found in cart");
    }

    public void updateQuantity(int productId, int newQuantity) {
        if (newQuantity <= 0) {
            System.out.println("Error: Quantity must be greater than 0. Use remove option to delete items.");
            return;
        }

        for (CartItem item : items) {
            if (item.getProduct().getId() == productId) {
                int oldQuantity = item.getQuantity();
                item.setQuantity(newQuantity);
                System.out.println("Updated " + item.getProduct().getName() + 
                    " quantity from " + oldQuantity + " to " + newQuantity);
                return;
            }
        }
        System.out.println("Error: Product not found in cart");
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("\nYour cart is empty!");
            return;
        }

        System.out.println("\n" + "=".repeat(85));
        System.out.println("YOUR SHOPPING CART");
        System.out.println("=".repeat(85));
        
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        
        System.out.println("=".repeat(85));
        System.out.printf("TOTAL: $%.2f\n", calculateTotal());
        System.out.println("=".repeat(85) + "\n");
    }

    public double calculateTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void clearCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is already empty");
            return;
        }
        items.clear();
        System.out.println("Cart cleared successfully!");
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }
}
