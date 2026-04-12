class Order {
    public String orderId;
    public String orderDate;
    public double totalAmount;
    public String paymentStatus; // e.g., Paid, Pending
    public String deliveryAddress;

    public void displayOrderInfo() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Date: " + orderDate);
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("Payment: " + paymentStatus);
        System.out.println("Delivery to: " + deliveryAddress);
    }
}