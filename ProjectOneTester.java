public class ProjectOneTester {
    /**
    * Online shopping has surged recently, especially after the COVID-19 pandemic. 
    * This project aims to develop an Online Shopping System that allows customers to browse products, 
    * manage a shopping cart, place orders, and pay for their order. 
    * The system will include a catalogue of products, such as general items and electronics with monthly warranties, 
    * and will handle customer information, cart contents, order summaries, and payment methods. 
    * Key features will include diplaysing product information, managing cart items, generating order details, and 
    * payment methods. 
    * 
    * To implement this, the project will consist of several classes: 
    * Product -> will serve as the superclass with attributes like name, price, and productID. Compares if items are equal
    * and compares the prices of any two items
    * Electronics -> will inherit Product and includes monthly warranty.
    * Customer -> manage customer data and their shopping cart.
    * Order -> handle purchased items and total cost calculations.
    * PaymentMethod -> handles payment methods, which includes paying by cards or PayPal
    * ProjectOneTester -> demonstrate the program’s functionality.
     */

     /**
    * The 2 classes that satisfy the requirement of having at least 2 meaningful methods are located in:
    * Customer.java and Order.java
    */
    public static void main(String[] args) {
        // Create products and electronics
        Product book = new Product("Harry Potter and the Philosopher's Stone", 29.99, "B001");
        Electronics phone = new Electronics("Phone", 1200.99, "E001", 250);
        Product notebook = new Product("Notebook", 10.99, "N001"); // Using the constructor with a default price ($15.99)

        // Create customer and order
        Customer customer = new Customer("Neel Jadav");
        Order order = new Order();

        // Demonstrates adding/removing from cart and viewing contents in the cart
        customer.addToCart(book);
        customer.removeFromCart(phone); // Phone isn't in cart yet, so it should print an error message
        customer.addToCart(phone);
        customer.addToCart(notebook);
        customer.viewCart();
        
        customer.removeFromCart(phone);
        customer.viewCart();

        // Adding products to order
        order.addProduct(phone, customer.getCart()); // Not in cart, so error message should print
        order.addProduct(book, customer.getCart());
        order.addProduct(notebook, customer.getCart());
        customer.addToCart(phone);
        order.addProduct(phone, customer.getCart());
        order.displayOrder();

        // Creating payment methods
        PaymentMethod creditCard = new PaymentMethod("Credit Card", "1234-5678-9012-3456", "John Smith", "12/26");
        PaymentMethod paypal = new PaymentMethod("PayPal");

        System.out.println("\n" + creditCard.toString());
        creditCard.processPayment(order.getTotalAmount());

        System.out.println("\n" + paypal.toString());
        paypal.processPayment(order.getTotalAmount());

        // Demonstrating overridden methods
        System.out.println();
        System.out.println(book.toString());
        System.out.println(phone.toString());
        System.out.println(notebook.toString());
        System.out.println(book.equals(new Product("Other Book", 10.99, "B001")));

        // Compare products by price using compareTo()
        System.out.println("\nComparing Products by Price:");
        if (book.compareTo(phone) < 0) {
            System.out.println(book.getName() + " is cheaper than " + phone.getName());
        } else if (book.compareTo(phone) > 0) {
            System.out.println(book.getName() + " is more expensive than " + phone.getName());
        } else {
            System.out.println(book.getName() + " and " + phone.getName() + " have the same price.");
        }
    }
}