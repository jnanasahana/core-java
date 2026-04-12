class Order {
    String orderID;
    String date;
    Product item;

    public void getOrderDetails() {
        System.out.println("Order ID: " + orderID );
		System.out.println(" Date: " + date);
        item.getProductDetails();
    }
}