public class Product implements Comparable<Product> {
    // Instance variables which are private
    private String name;
    private double price;
    private String productID;

    // Constructor
    public Product(String name, double price, String productID) {
        this.name = name;
        this.price = price;
        this.productID = productID;
    }

    // Getter Method
    public String getName() {
        return name;
    }

    // Setter Method
    public void setName(String name) {
        this.name = name;
    }

    // Getter Method
    public double getPrice() {
        return price;
    }

     // Setter Method
     public void setPrice(double price) {
        this.price = price;
    }

    // Getter Method
    public String getProduceID() {
        return productID;
    }

     // Setter Method
     public void setProductID(String productID) {
        this.productID = productID;
    }

    /**
     * Overriding the toString method to output the product information
     */
    @Override
    public String toString() {
        return "Name: " + name + ", Price: " + price + ", ProductID: " + productID;
    }

    /**
     * Overrding the equals method to compare if the product ID of two products are equal
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Product)) {
            return false;
        }

        Product product = (Product) o;
        return productID.equals(product.productID);
    }

    /**
     * Overriding the compareTo method to compare the prices of two products
     */
    @Override
    public int compareTo(Product p) {
        return Double.compare(this.price, p.price);
    }
}