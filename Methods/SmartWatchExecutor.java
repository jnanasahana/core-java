class SmartWatchExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Correctly call SmartWatch methods
        String brand = SmartWatch.getBrand();
        System.out.println("SmartWatch Brand: " + brand);

        double price = SmartWatch.getPrice();
        System.out.println("SmartWatch Price: " + price);

        String color = SmartWatch.getColor();
        System.out.println("SmartWatch Color: " + color);

        System.out.println("Main Ended");
    }
}