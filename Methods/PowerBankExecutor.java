class PowerBankExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Correctly call PowerBank methods
        String brand = PowerBank.getBrand();
        System.out.println("PowerBank Brand: " + brand);

        double price = PowerBank.getPrice();
        System.out.println("PowerBank Price: " + price);

        String color = PowerBank.getColor();
        System.out.println("PowerBank Color: " + color);

        System.out.println("Main Ended");
    }
}