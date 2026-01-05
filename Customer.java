import java.util.*;

public class Customer {
    private String name;
    private ArrayList<Product> cart = new ArrayList<>();

    // Constructor
    public Customer(String name) {
        this.name = name;
    }

    // Getter method
    public String getName() {
        return name;
    }

    // Setter method
    public void setName(String name) {
        this.name = name;
    }

    // Getter method
    public ArrayList<Product> getCart() {
        return cart;
    }

    /**
     * Adding a product object to the user's cart. This will be useful for
     * when the user wants to add these products to their cart.
     */
    public void addToCart(Product product) {
        cart.add(product);
        System.out.println(product.getName() + " added to cart!");
    }

    /**
     * Removes a product object from the user's cart. This method first checks if
     * the product they want to remove is in their cart, if it's not then a message
     * will show telling them that the product isn't in their cart. 
     */
    public void removeFromCart(Product product) {
        if (cart.contains(product)) {
            cart.remove(product);
            System.out.println(product.getName() + " removed from cart");
        } else {
            System.out.println("You tried to remove " + product.getName() + ", but it was not found in your cart.");
        }
    }

    /**
     * Allows the user to view what they have in their cart
     */
    public void viewCart() {
        System.out.println("\nShopping cart of " + name + ":");
        for (int i = 0; i < cart.size(); i++) {
            System.out.println(cart.get(i));
        }
    }
}