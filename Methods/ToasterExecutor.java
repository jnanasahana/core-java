class ToasterExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = Toaster.getBrand();
        System.out.println("Toaster Brand: " + brand);

        double price = Toaster.getPrice();
        System.out.println("Toaster Price: " + price);

        String color = Toaster.getColor();
        System.out.println("Toaster Color: " + color);

        System.out.println("Main Ended");
    }
}