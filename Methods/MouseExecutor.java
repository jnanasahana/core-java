class MouseExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Call Mouse methods
        String brand = Mouse.getBrand();
        System.out.println("Mouse Brand: " + brand);

        double price = Mouse.getPrice();
        System.out.println("Mouse Price: " + price);

        String color = Mouse.getColor();
        System.out.println("Mouse Color: " + color);

        System.out.println("Main Ended");
    }
}