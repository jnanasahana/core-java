class EarbudsExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Call Earbuds methods correctly
        String brand = Earbuds.getBrand();
        System.out.println("Earbuds Brand: " + brand);

        double price = Earbuds.getPrice();
        System.out.println("Earbuds Price: " + price);

        String color = Earbuds.getColor();
        System.out.println("Earbuds Color: " + color);

        System.out.println("Main Ended");
    }
}