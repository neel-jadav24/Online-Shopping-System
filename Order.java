import java.util.*;

public class Order {
    private ArrayList<Product> orderedProducts = new ArrayList<>();
    private double totalAmount;
    private boolean inCart;

    // Constructor
    public Order() {
        totalAmount = 0.0;
    }

    // Getter Method
    public double getTotalAmount() {
        return totalAmount;
    }

    // Getter Method
    public boolean getInCart() {
        return inCart;
    }

    // Setter method
    public void setInCart(boolean inCart) {
        inCart = false;
    }

    /**
     * This method add products into the user's order. However, the product must be
     * in the user's cart first. If the user attempts to add an item that isn't in their
     * cart, then a message will show to tell them. Adding items into the cart is required
     * for displaying what contents are in the cart
     */
    public void addProduct(Product product, ArrayList<Product> cart) { 
        // Check if the product is in the cart
        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).equals(product)) {
                inCart = true;
                break;
            }
        }

        // Add to order if in cart, otherwise print error message
        if (inCart) {
            orderedProducts.add(product);
            totalAmount += product.getPrice();
            System.out.println(product.getName() + " added to order.");
        } else {
            System.out.println("Cannot add " + product.getName() + " to your order. It is not in your cart. Add " + product.getName() + " to your cart.");
        }
    }

    /**
     * Displays the user's cart to them.
     */
    public void displayOrder() {
        System.out.println("\nOrder Details:");
        if (orderedProducts.isEmpty()) {
            System.out.println("Your order is empty.");
        } else {
            for (int i = 0; i < orderedProducts.size(); i++) {
                System.out.println(orderedProducts.get(i));
            }
            System.out.println("Total Amount: $" + totalAmount);
        }
    }
}