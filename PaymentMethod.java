public class PaymentMethod {
    private String paymentType;
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;

    // Constructor for non-card payments (like PayPal)
    public PaymentMethod(String paymentType) {
        this.paymentType = paymentType;
    }

    // Overloaded constructor for card payments (credit/debit card)
    public PaymentMethod(String paymentType, String cardNumber, String cardHolderName, String expiryDate) {
        this.paymentType = paymentType;
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
    }

    // Getter Method
    public String getPaymentType() {
        return paymentType;
    }

    // Getter Method
    public String getCardNumber() {
        return cardNumber;
    }

    // Getter Method
    public String getCardHolderName() {
        return cardHolderName;
    }

    // Getter Method
    public String getExpiryDate() {
        return expiryDate;
    }

    /**
     * If the uaer wants to pay by card, then a message will appear shownig that their
     * payment is being processed, which then shows them the card holder's name and then 
     * shows that their payment went through. If the payment method is PayPal, then a
     * different message will show.
     */
    public void processPayment(double amount) {
        if (paymentType.equals("Credit Card") || paymentType.equals("Debit Card")) {
            System.out.println("Processing " + paymentType + " payment for $" + amount + "...");
            System.out.println("Cardholder: " + cardHolderName);
            System.out.println("Payment successful!");
        } else if (paymentType.equalsIgnoreCase("PayPal")) {
            System.out.println("Processing PayPal payment for $" + amount + "...");
            System.out.println("Payment successful!");
        } else {
            System.out.println("Unknown payment method.");
        }
    }

    /**
     * showing payment information depending on choice of payment
     */
    @Override
    public String toString() {
        if (paymentType.equals("Credit Card") || paymentType.equals("Debit Card")) {
            return "Payment Method: " + paymentType + " (Cardholder: " + cardHolderName + ")";
        } else {
            return "Payment Method: " + paymentType;
        }
    }
}