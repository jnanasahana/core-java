class RefrigeratorExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Correctly call Refrigerator methods
        String brand = Refrigerator.getBrand();
        System.out.println("Refrigerator Brand: " + brand);

        double price = Refrigerator.getPrice();
        System.out.println("Refrigerator Price: " + price);

        String color = Refrigerator.getColor();
        System.out.println("Refrigerator Color: " + color);

        System.out.println("Main Ended");
    }
}