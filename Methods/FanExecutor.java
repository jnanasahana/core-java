class FanExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Call Fan methods
        String brand = Fan.getBrand();
        System.out.println("Fan Brand: " + brand);

        double price = Fan.getPrice();
        System.out.println("Fan Price: " + price);

        String color = Fan.getColor();
        System.out.println("Fan Color: " + color);

        System.out.println("Main Ended");
    }
}