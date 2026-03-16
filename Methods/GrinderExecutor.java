class GrinderExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = Grinder.getBrand();
        System.out.println("Grinder Brand: " + brand);

        double price = Grinder.getPrice();
        System.out.println("Grinder Price: " + price);

        String color = Grinder.getColor();
        System.out.println("Grinder Color: " + color);

        System.out.println("Main Ended");
    }
}