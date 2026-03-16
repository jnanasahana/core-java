class MicrowaveExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Call Microwave methods
        String brand = Microwave.getBrand();
        System.out.println("Microwave Brand: " + brand);

        double price = Microwave.getPrice();
        System.out.println("Microwave Price: " + price);

        String color = Microwave.getColor();
        System.out.println("Microwave Color: " + color);

        System.out.println("Main Ended");
    }
}