class IronBoxExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = IronBox.getBrand();
        System.out.println("IronBox Brand: " + brand);

        double price = IronBox.getPrice();
        System.out.println("IronBox Price: " + price);

        String color = IronBox.getColor();
        System.out.println("IronBox Color: " + color);

        System.out.println("Main Ended");
    }
}