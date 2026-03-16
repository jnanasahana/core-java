class PrinterExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Call Printer methods
        String brand = Printer.getBrand();
        System.out.println("Printer Brand: " + brand);

        double price = Printer.getPrice();
        System.out.println("Printer Price: " + price);

        String color = Printer.getColor();
        System.out.println("Printer Color: " + color);

        System.out.println("Main Ended");
    }
}