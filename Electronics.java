public class Electronics extends Product {
    private int warranty;

    // Constructor
    public Electronics(String name, double price, String productID, int warranty) {
        super(name, price, productID); // calling Product's constructor
        this.warranty = warranty;
    }

    // Getter method
    public int getWarranty() {
        return warranty;
    }

    // Setter method
    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    /**
     * Overriding the toString method to output the information about the electronic item
     */
    @Override
    public String toString() {
        return super.toString() + ", Warranty: " + warranty + " months";
    }
}