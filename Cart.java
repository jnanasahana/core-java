class Cart {
    public String cartId;
    public int itemCount;
    public String lastUpdated;
    public boolean isDiscountApplied;
    public Order order; // Association (Has-A)

    public void showCartDetails() {
        System.out.println("--- Shopping Cart Details ---");
        System.out.println("Cart ID: " + cartId);
        System.out.println("Items in Cart: " + itemCount);
        System.out.println("Last Active: " + lastUpdated);
        System.out.println("Discount: " + (isDiscountApplied ? "Yes" : "No"));
        if (order != null) {
            System.out.println("--- Linked Order Information ---");
            order.displayOrderInfo();
        }
        System.out.println("-----------------------------");
    }
}