class OrderExecutor {
    public static void main(String[] args) {
        Order o = new Order();
        Product p = new Product();
        p.productName = "MacBook Pro"; 
		p.price = 1999.99; 
		p.category = "Electronics";
        o.orderID = "ORD-776"; 
		o.date = "2026-04-09";
		o.item = p;
        o.getOrderDetails();
    }
}