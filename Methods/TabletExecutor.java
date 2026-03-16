class TabletExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Correctly call Tablet methods
        String brand = Tablet.getBrand();
        System.out.println("Tablet Brand: " + brand);

        double price = Tablet.getPrice();
        System.out.println("Tablet Price: " + price);

        String color = Tablet.getColor();
        System.out.println("Tablet Color: " + color);

        System.out.println("Main Ended");
    }
}